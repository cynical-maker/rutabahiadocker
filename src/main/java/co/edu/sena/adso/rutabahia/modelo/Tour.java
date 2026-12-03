package co.edu.sena.adso.rutabahia.modelo;
 
import java.math.BigDecimal;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
 
// Un tour en lancha que la agencia ofrece. Cada atributo es una columna de la tabla "tour".
@Entity
@Table(name = "tour")
public class Tour {
 
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
 
    @NotBlank(message = "Escriba el nombre del tour")
    @Size(max = 100, message = "Máximo 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombre;
 
    @NotBlank(message = "Escriba el destino")
    @Size(max = 80, message = "Máximo 80 caracteres")
    @Column(nullable = false, length = 80)
    private String destino;
 
    @NotNull(message = "Escriba el precio")
    @Min(value = 10000, message = "El precio mínimo es $10.000")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal precio;
 
    @NotNull(message = "Escriba el cupo")
    @Min(value = 1, message = "Mínimo 1 pasajero")
    @Max(value = 40, message = "Máximo 40 pasajeros")
    @Column(nullable = false)
    private Integer cupo;
 
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }
    public BigDecimal getPrecio() { return precio; }
    public void setPrecio(BigDecimal precio) { this.precio = precio; }
    public Integer getCupo() { return cupo; }
    public void setCupo(Integer cupo) { this.cupo = cupo; }
}