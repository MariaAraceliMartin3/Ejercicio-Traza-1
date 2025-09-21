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

public class Pais {
    private Long id;
    private String nombre;
    //Relaciones
    private Set<Provincia> provincias = new HashSet<>();

    @Override
    public String toString() {
        return "Pais{" +
                "id= " + id + ", nombre= " + nombre +
                '}';
    }
}
