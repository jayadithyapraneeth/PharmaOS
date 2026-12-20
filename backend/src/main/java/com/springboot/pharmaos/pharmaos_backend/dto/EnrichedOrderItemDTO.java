package com.springboot.pharmaos.pharmaos_backend.dto;

import java.math.BigDecimal;

public record EnrichedOrderItemDTO(
        String productid,
        Integer quantity,
        BigDecimal unitprice,
        String productName,
        String genericName,
        String dosageForm,
        String strength
) {}
