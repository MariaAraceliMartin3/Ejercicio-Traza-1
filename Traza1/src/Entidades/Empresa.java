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

public class Empresa {
    private Long id;
    private String nombre;
    private String razonSocial;
    private Long cuit;
    private String logo;
    //Relaciones
    private Set<Sucursal> sucursales = new HashSet<>(); //Posee n sucursales


    @Override
    public String toString() {
        return "Empresa{" +
                "id= " + id + ", nombre= " + nombre + ", razonSocial= " + razonSocial +
                ", cuit= " + cuit + ", logo= " + logo +
                '}';
    }
}
