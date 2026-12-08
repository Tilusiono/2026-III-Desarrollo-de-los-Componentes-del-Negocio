package org.idat.proyecto_inche.mysql.dto.response;

import java.math.BigDecimal;
import java.time.LocalDate;

public record TipoCambioApiResponse(
        LocalDate date,
        String base,
        String quote,
        BigDecimal rate
) {}