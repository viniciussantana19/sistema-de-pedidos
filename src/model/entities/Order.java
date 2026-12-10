package model.entities;

import model.enums.OrderStatus;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class Order {

    private LocalDateTime moment;
    private OrderStatus status;
    private Client client;

    private List<OrderItem> itens = new ArrayList<>();

    public Order(LocalDateTime moment, OrderStatus status, Client client) {
        this.moment = moment;
        this.status = status;
        this.client = client;
    }

    public LocalDateTime getMoment() {
        return moment;
    }

    public void setMoment(LocalDateTime moment) {
        this.moment = moment;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<OrderItem> getItens() {
        return itens;
    }

    public void addItem(OrderItem item) {
        itens.add(item);
    }

    public void removeItem(OrderItem item) {
        itens.remove(item);
    }

    public Double totalValue() {

        double totalPrice = 0;

        for (OrderItem total : itens) {
            totalPrice += total.subTotal();
        }

        return totalPrice;
    }

    DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    @Override
    public String toString() {

        StringBuilder sb = new StringBuilder();

        sb.append("ORDER SUMMARY\n");
        sb.append("Moment: ").append(moment.format(fmt)).append("\n");
        sb.append("Status: ").append(status).append("\n");
        sb.append("Client: ").append(client.getName()).append("\n");

        sb.append("\nORDER ITEMS:\n");

        for (OrderItem item : itens) {
            sb.append(item).append("\n");
        }

        sb.append("\nTotal Price: $");
        sb.append(String.format("%.2f", totalValue()));

        return sb.toString();
    }
}
