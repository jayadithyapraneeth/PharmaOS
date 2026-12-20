package com.springboot.pharmaos.pharmaos_backend.dto.projection;

import java.math.BigDecimal;

public interface FactoryProductDetailProjection {

    String getManufacturerId();
    String getFactoryCompanyName();
    String getProductId();
    String getProductName();
    String getDrugStrength();

    String getCasNumber();
    String getChemicalGrade();
    BigDecimal getPurityPercentage();
    String getDosageForm();
    String getRegulatoryCertificates();

    BigDecimal getUnitPrice();
    Integer getMinOrderQuantity();
    Integer getLeadTimeDays();
    Long getFactoryAvailableStock();

}
