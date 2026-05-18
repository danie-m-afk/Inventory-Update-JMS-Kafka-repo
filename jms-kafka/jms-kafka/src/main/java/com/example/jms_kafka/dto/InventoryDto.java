package com.example.jms_kafka.dto;
import jakarta.xml.bind.annotation.XmlRootElement;
@XmlRootElement(name = "inventory")
public class InventoryDto {

    private String itemId;
    private int quantity;
    private String warehouse;
    private String timestamp;

    public String getItemId() { return itemId; }
    public void setItemId(String itemId) { this.itemId = itemId; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public String getWarehouse() { return warehouse; }
    public void setWarehouse(String warehouse) { this.warehouse = warehouse; }

    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
