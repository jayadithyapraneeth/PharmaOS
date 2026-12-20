package com.springboot.pharmaos.pharmaos_backend.dto;

import com.springboot.pharmaos.pharmaos_backend.entity.OrderItemStructure;
import com.springboot.pharmaos.pharmaos_backend.entity.OrderStatus;
import com.springboot.pharmaos.pharmaos_backend.entity.UserDetails;
import com.springboot.pharmaos.pharmaos_backend.entity.UserRole;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

public record OrderHistoryResponseDTO(
        String orderId,
        String sellerId,
        String sellerOrganizationName,
        UserRole sellerRole,
        UserDTO buyer,
        String buyerOrganizationName,
        String buyerContactPersonName,
        String buyerContactPersonPhone,
        OrderStatus status,
        List<EnrichedOrderItemDTO> orderitems,
        //List<OrderItemStructure> orderitems,
        BigDecimal subtotalAmount,
        BigDecimal logisticsCost,
        String deliveryAddress,
        LocalDate requestedDeliveryDate,
        Boolean deliveryDeducted,
        OffsetDateTime date,
        OffsetDateTime updatedat
) {}
