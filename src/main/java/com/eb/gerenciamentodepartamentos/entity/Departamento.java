package com.eb.gerenciamentodepartamentos.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity(name = "Departamento")
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "tb_departamento")
public class Departamento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nm_departamento", nullable = false)
    private String nome;

    @Column(name = "ds_localizacao", nullable = false)
    private String localizacao;

}
