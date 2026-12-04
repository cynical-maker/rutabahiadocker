package co.edu.sena.adso.rutabahia;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RutabahiaApplication {

	private static final String[] PREFIJOS = {
		"jdbc:postgresql://", "jdbc://", "postgres://", "postgresql://", "jdbc:"
	};

	public static void main(String[] args) {
		prepararConexion();
		SpringApplication.run(RutabahiaApplication.class, args);
	}

	/**
	 * Render entrega la URL con formatos como "postgres://usuario:clave@host/bd"
	 * o "jdbc://usuario:clave@host/bd". El driver pgjdbc solo acepta
	 * "jdbc:postgresql://host:puerto/bd" y NO entiende "usuario:clave@" dentro
	 * de la URL, así que normalizamos antes de que Spring cree el DataSource.
	 * Si no hay DB_USER / DB_PASSWORD, se toman de la propia URL.
	 */
	private static void prepararConexion() {
		String url = System.getenv("DB_URL");
		if (esVacio(url)) {
			url = System.getenv("DATABASE_URL");
		}
		if (esVacio(url)) {
			return;
		}

		String resto = url;
		for (String prefijo : PREFIJOS) {
			if (resto.startsWith(prefijo)) {
				resto = resto.substring(prefijo.length());
				break;
			}
		}

		URI uri;
		try {
			uri = URI.create("//" + resto);
		} catch (Exception ignorado) {
			return;
		}
		if (uri.getHost() == null) {
			return;
		}

		StringBuilder jdbc = new StringBuilder("jdbc:postgresql://").append(uri.getHost());
		if (uri.getPort() != -1) {
			jdbc.append(':').append(uri.getPort());
		}
		if (uri.getPath() != null && !uri.getPath().isBlank()) {
			jdbc.append(uri.getPath());
		}
		if (uri.getQuery() != null && !uri.getQuery().isBlank()) {
			jdbc.append('?').append(uri.getQuery());
		}
		System.setProperty("spring.datasource.url", jdbc.toString());

		String userInfo = uri.getUserInfo();
		if (userInfo != null && userInfo.contains(":")) {
			String usuario = decodificar(userInfo.substring(0, userInfo.indexOf(':')));
			String clave = decodificar(userInfo.substring(userInfo.indexOf(':') + 1));

			if (esVacio(System.getenv("DB_USER"))) {
				System.setProperty("spring.datasource.username", usuario);
			}
			if (esVacio(System.getenv("DB_PASSWORD"))) {
				System.setProperty("spring.datasource.password", clave);
			}
		}
	}

	private static boolean esVacio(String valor) {
		return valor == null || valor.isBlank();
	}

	private static String decodificar(String valor) {
		return URLDecoder.decode(valor, StandardCharsets.UTF_8);
	}

}
