package org.idat.proyecto_inche.mongodb.modelo;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum Categoria {
    CATEGORIA1(1,"Top1"),
    CATEGORIA2(2,"Top2"),
    CATEGORIA3(3,"Top3");

    private int codigo;
    private String descripcion;

    public static Categoria getCategoria(int codigo) {
        for (Categoria categoria : Categoria.values()) {
            if (categoria.getCodigo() == codigo) {
                return categoria;
            }
        }
        return null;
    }
}
