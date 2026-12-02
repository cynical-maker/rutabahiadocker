package co.edu.sena.adso.rutabahia.repositorio;
 
import java.util.List;
 
import org.springframework.data.jpa.repository.JpaRepository;
 
import co.edu.sena.adso.rutabahia.modelo.Tour;
 
// Spring Data crea la implementación: findAll, findById, save, deleteById… sin escribir SQL.
public interface TourRepository extends JpaRepository<Tour, Long> {
 
    List<Tour> findAllByOrderByPrecioAsc();
}