package entity;

public class OrderDetail {
    private int productId;
    private int quantity;

    public OrderDetail(int productId, int quantity) {
        this.productId = productId;
        this.quantity = quantity;
    }

    public int getQuantity() {
        return quantity;
    }
    public int getProductId() {
        return productId;
    }
}
