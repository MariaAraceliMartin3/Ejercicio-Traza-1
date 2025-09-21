package Entidades;

import lombok.*;
import lombok.experimental.SuperBuilder;
import java.time.LocalTime;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@SuperBuilder

public class Sucursal {
    private Long id;
    private String nombre;
    private LocalTime horarioApertura;
    private LocalTime horarioCierre;
    private Boolean es_Casa_Matriz;
    //Relaciones
    private Empresa empresa; //Pertenece a una empresa
    private Domicilio domicilio; //Ubicada en un domicilio

    @Override
    public String toString() {
        return "Sucursal{" +
                "id= " + id + ", nombre= " + nombre + ", horarioApertura= " + horarioApertura +
                ", horarioCierre= " + horarioCierre + ", esCasaMatriz =" + es_Casa_Matriz +
                ", empresa= " + (empresa != null ? empresa.getNombre() : null) + //Muestra la empresa (si no es nula). Evita la recursion infinita.
                ", domicilio= " + (domicilio != null ? domicilio.getCalle() : null) + //Muestra el domicilio (si no es nulo). Evita la recursion infinita.
                '}';
    }

}
