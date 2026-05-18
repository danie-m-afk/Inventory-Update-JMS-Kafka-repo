package com.example.jms_kafka_serviceB.dto;

import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "inventory")
public class InventoryDto {

    private String itemId;
    private int quantity;
    private String warehouse;
    private String timestamp;

    public InventoryDto() {}

    public InventoryDto(String itemId, int quantity, String warehouse, String timestamp) {
        this.itemId = itemId;
        this.quantity = quantity;
        this.warehouse = warehouse;
        this.timestamp = timestamp;
    }

    public String getItemId() {
        return itemId;
    }

    public void setItemId(String itemId) {
        this.itemId = itemId;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public String getWarehouse() {
        return warehouse;
    }

    public void setWarehouse(String warehouse) {
        this.warehouse = warehouse;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}