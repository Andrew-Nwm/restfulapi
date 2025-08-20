package com.andrew.restfulapi.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.*;
import org.hibernate.validator.constraints.Length;

@Entity //Modela como entidad
@Table(name = "locals") //Nombre de la tabla
@Data //Capa de datos
@AllArgsConstructor
@NoArgsConstructor
@Builder //Patrón Builder
public class Local {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    @NotBlank(message = "Please add the name")
    private String name;

    @NotBlank(message = "Please add the code")
    @Length(min = 4, max = 15)
    private String code;

    @NotBlank(message = "Please add the floor")
    private String floor;

}
