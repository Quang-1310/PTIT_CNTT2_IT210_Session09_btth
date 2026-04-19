package org.example.ptit_cntt2_it210_session09_btth.model;

public class OrderDto {
    private int id;
    private int customerId;

    public OrderDto() {
    }

    public OrderDto(int id, int customerId) {
        this.id = id;
        this.customerId = customerId;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }
}
