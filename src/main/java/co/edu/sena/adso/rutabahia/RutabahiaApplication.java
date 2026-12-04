package co.edu.sena.adso.rutabahia;

import java.net.URI;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RutabahiaApplication {

	public static void main(String[] args) {
		prepararConexion();
		SpringApplication.run(RutabahiaApplication.class, args);
	}

	/**
	 * Render (y Heroku, Railway, etc.) entregan la URL de PostgreSQL como
	 * "postgres://usuario:clave@host:5432/bd", pero el driver JDBC exige que
	 * empiece con "jdbc:postgresql://". Normalizamos esa URL antes de que
	 * Spring cree el DataSource. También aprovechamos las credenciales que
	 * vienen dentro de la URL si no se pasan en DB_USER / DB_PASSWORD.
	 */
	private static void prepararConexion() {
		String url = System.getenv("DB_URL");
		if (url == null || url.isBlank()) {
			url = System.getenv("DATABASE_URL");
		}
		if (url == null || url.isBlank() || url.startsWith("jdbc:")) {
			return;
		}

		if (!url.startsWith("postgres://") && !url.startsWith("postgresql://")) {
			return;
		}

		URI uri;
		try {
			uri = URI.create(url);
		} catch (Exception ignorado) {
			return;
		}

		// jdbc:postgresql://host:puerto/bd?params  (sin usuario:clave@, que pgjdbc no entiende)
		StringBuilder jdbc = new StringBuilder("jdbc:postgresql://");
		if (uri.getHost() != null) {
			jdbc.append(uri.getHost());
		}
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

			if (System.getenv("DB_USER") == null || System.getenv("DB_USER").isBlank()) {
				System.setProperty("spring.datasource.username", usuario);
			}
			if (System.getenv("DB_PASSWORD") == null || System.getenv("DB_PASSWORD").isBlank()) {
				System.setProperty("spring.datasource.password", clave);
			}
		}
	}

	private static String decodificar(String valor) {
		return URLDecoder.decode(valor, StandardCharsets.UTF_8);
	}

}
