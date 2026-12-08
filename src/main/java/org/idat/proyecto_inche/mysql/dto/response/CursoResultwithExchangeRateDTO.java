package org.idat.proyecto_inche.mysql.dto.response;

import org.idat.proyecto_inche.mysql.modelo.Moneda;
import java.math.BigDecimal;

public record CursoResultwithExchangeRateDTO(
     Long id,
     String nombre,
     Integer creditos,
     BigDecimal precioOriginal,
     BigDecimal precioConvertido,
     Moneda monedaOrigial,
     Moneda monedaConvertida
){
}
