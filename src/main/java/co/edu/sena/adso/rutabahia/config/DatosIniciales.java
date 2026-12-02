package co.edu.sena.adso.rutabahia.config;
 
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
 
import co.edu.sena.adso.rutabahia.modelo.Tour;
import co.edu.sena.adso.rutabahia.repositorio.TourRepository;
 
// Se ejecuta una vez cada vez que la aplicación arranca.
// Si la tabla está vacía, guarda cuatro tours de ejemplo.
@Component
public class DatosIniciales implements CommandLineRunner {
 
    private final TourRepository tours;
 
    public DatosIniciales(TourRepository tours) {
        this.tours = tours;
    }
 
    @Override
    public void run(String... args) {
        if (tours.count() > 0) {
            return; // ya hay datos: no se duplican
        }
        tours.save(nuevo("Atardecer en la bahía", "Bahía de Cartagena", 85000, 30));
        tours.save(nuevo("Islas del Rosario", "Isla Grande", 180000, 25));
        tours.save(nuevo("Playa Blanca express", "Barú", 120000, 20));
        tours.save(nuevo("Ruta de los manglares", "La Boquilla", 60000, 12));
    }
 
    private Tour nuevo(String nombre, String destino, int precio, int cupo) {
        Tour t = new Tour();
        t.setNombre(nombre);
        t.setDestino(destino);
        t.setPrecio(precio);
        t.setCupo(cupo);
        return t;
    }
}