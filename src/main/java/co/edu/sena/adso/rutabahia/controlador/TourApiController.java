package co.edu.sena.adso.rutabahia.controlador;
 
import java.util.List;
 
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
 
import co.edu.sena.adso.rutabahia.modelo.Tour;
import co.edu.sena.adso.rutabahia.repositorio.TourRepository;
 
// API REST: los mismos datos en JSON, para comprobar rápido desde el navegador o con curl.
@RestController
public class TourApiController {
 
    private final TourRepository tours;
 
    public TourApiController(TourRepository tours) {
        this.tours = tours;
    }
 
    @GetMapping("/api/tours")
    public List<Tour> listar() {
        return tours.findAllByOrderByPrecioAsc();
    }
}