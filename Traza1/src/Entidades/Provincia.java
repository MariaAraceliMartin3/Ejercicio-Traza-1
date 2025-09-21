package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.HashSet;
import java.util.Set;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder

public class Provincia {
    private Long id;
    private String nombre;
    //Relaciones
    private Pais pais; //Pertenece a un pais
    private Set<Localidad> localidades = new HashSet<>(); //Posee n localidades

    @Override
    public String toString() {
        return "Provincia{" +
                "id= " + id + ", nombre= " + nombre +
                ", pais= " + (pais != null ? pais.getNombre() : null) + //Muestra el nombre del pais (si no es nulo). Evita la recursion infinita
                '}';
    }
}
