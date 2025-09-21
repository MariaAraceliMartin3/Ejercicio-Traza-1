package Entidades;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.experimental.SuperBuilder;
import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder

public class Localidad {
    private Long id;
    private String nombre;
    //Relaciones
    private Provincia provincia; //Pertenece a una provincia
    private Set<Domicilio> domicilios = new HashSet<>(); //Posee n domicilios

    @Override
    public String toString() {
        return "Localidad{" +
                "id= " + id + ", nombre= " + nombre +
                ", provincia= " + (provincia != null ? provincia.getNombre() : null) + //Muestra la provincia a la que pertenece la localidad (si tiene). Evita la recursion infinita.
                '}';
    }
}
