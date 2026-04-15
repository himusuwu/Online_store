package task06;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;

public class Order implements Comparable<Order> {
    private static int orderCounter;
    private final int orderNumber;
    private final String customerName;
    private final List<OrderItem> items;
    private final LocalDate orderDate;
    private OrderStatus status;

    public Order(String customerName) {
        orderNumber = ++orderCounter;
        this.customerName = customerName;
        items = new ArrayList<>();
        orderDate = LocalDate.now();
        status = OrderStatus.NEW;
    }

    public int getOrderNumber() {
        return orderNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public List<OrderItem> getItems() {
        return items;
    }

    public LocalDate getOrderDate() {
        return orderDate;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void setStatus(OrderStatus status) {
        this.status = status;
    }

    public void addItem(Product product, int quantity) {
        int state = product.getStockQuantity();

        if (state < quantity) {
            throw new IllegalStateException("There are not enough products!");
        }

        items.add(new OrderItem(product, quantity));

        product.sell(quantity);
    }

    public BigDecimal calculateTotalValue() {
        BigDecimal total = BigDecimal.ZERO;

        for (OrderItem item : items) {
            total = total.add(item.calculateLineTotal());
        }

        return total;
    }

    public int getItemsCount() {
        return items.size();
    }

    public int getTotalProductCount() {
        int total = 0;

        for (OrderItem item : items) {
            total += item.getQuantity();
        }

        return total;
    }

    public EnumMap<Category, Integer> getCategoryStatistics() {
        EnumMap<Category, Integer> statistics = new EnumMap<>(Category.class);

        for (OrderItem item : items) {
            Category cat = item.getProduct().getCategory();
            Integer current = statistics.get(cat);

            if (current == null) {
                statistics.put(cat, item.getQuantity());
            } else {
                statistics.put(cat, current + item.getQuantity());
            }
        }

        return statistics;
    }

    @Override
    public int compareTo(Order other) {
        int comparison = this.orderDate.compareTo(other.orderDate);
        return comparison;
    }

    @Override
    public String toString() {
        return String.format(
                "ORDER #%04d | %s | %s | $%.2f | Items: %d | Status: %s",
                orderNumber,
                customerName,
                orderDate.format(DateTimeFormatter.ofPattern("MM/dd/yyyy")),
                calculateTotalValue(),
                items.size(),
                status.getDescription());
    }

    public void displayDetails() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");

        System.out.println("=".repeat(80));
        System.out.printf("ORDER #%04d%n", orderNumber);
        System.out.println("=".repeat(80));
        System.out.printf("Customer: %s%n", customerName);
        System.out.printf("Date: %s%n", orderDate.format(formatter));
        System.out.printf("Status: %s%n", status.getDescription());
        System.out.println("-".repeat(80));

        for (OrderItem item : items) {
            System.out.printf("%s | %d pcs%n", item.getProduct().getName(), item.getQuantity());
            System.out.printf("  Unit price: $%.2f | Qty: %d | Line total: $%.2f%n",
                    item.getProduct().getPriceAfterDiscount(),
                    item.getQuantity(),
                    item.calculateLineTotal());
        }

        System.out.println("-".repeat(80));
        System.out.printf("Total order value: $%.2f%n", calculateTotalValue());
        System.out.println("=".repeat(80));
    }
}