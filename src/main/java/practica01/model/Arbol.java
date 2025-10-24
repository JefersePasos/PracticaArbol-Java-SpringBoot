package practica01.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "arbol")
public class Arbol {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_arbol")  // <--- Esta es la clave
    private Long id;

    @Column(name = "nombre_comun")
    private String nombreComun;

    @Column(name = "tipo_flor")
    private String tipoFlor;

    @Column(name = "dureza_madera")
    private double durezaMadera;

    @Column(name = "altura_promedio_metros")
    private double alturaPromedioMetros;

    @Column(name = "ruta_imagen")
    private String rutaImagen;
}