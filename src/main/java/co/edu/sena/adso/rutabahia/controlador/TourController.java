package co.edu.sena.adso.rutabahia.controlador;
 
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
 
import co.edu.sena.adso.rutabahia.modelo.Tour;
import co.edu.sena.adso.rutabahia.repositorio.TourRepository;
import jakarta.validation.Valid;
 
// Páginas web (Thymeleaf): lista de tours, formulario y eliminar.
@Controller
public class TourController {
 
    private final TourRepository tours;
 
    public TourController(TourRepository tours) {
        this.tours = tours;
    }
 
    @GetMapping("/")
    public String lista(Model model) {
        model.addAttribute("tours", tours.findAllByOrderByPrecioAsc());
        return "tours/lista";
    }
 
    @GetMapping("/tours/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("tour", new Tour());
        return "tours/formulario";
    }
 
    @PostMapping("/tours")
    public String guardar(@Valid @ModelAttribute("tour") Tour tour, BindingResult errores, RedirectAttributes flash) {
        if (errores.hasErrors()) {
            return "tours/formulario";
        }
        tours.save(tour);
        flash.addFlashAttribute("mensaje", "Tour «" + tour.getNombre() + "» guardado");
        return "redirect:/";
    }
 
    @PostMapping("/tours/{id}/eliminar")
    public String eliminar(@PathVariable Long id, RedirectAttributes flash) {
        tours.deleteById(id);
        flash.addFlashAttribute("mensaje", "Tour eliminado");
        return "redirect:/";
    }
}