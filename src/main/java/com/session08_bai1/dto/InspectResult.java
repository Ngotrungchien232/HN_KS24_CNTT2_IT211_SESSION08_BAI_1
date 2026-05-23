package com.session08_bai1.dto;

public class InspectResult {

    private Long totalQuantity;
    private Double totalValue;

    public InspectResult() {
    }

    public InspectResult(Long totalQuantity, Double totalValue) {
        this.totalQuantity = totalQuantity;
        this.totalValue = totalValue;
    }

    public Long getTotalQuantity() {
        return totalQuantity;
    }

    public void setTotalQuantity(Long totalQuantity) {
        this.totalQuantity = totalQuantity;
    }

    public Double getTotalValue() {
        return totalValue;
    }

    public void setTotalValue(Double totalValue) {
        this.totalValue = totalValue;
    }
}
