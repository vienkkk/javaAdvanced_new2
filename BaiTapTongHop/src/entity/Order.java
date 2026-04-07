package entity;

import java.sql.Timestamp;

public class Order {
    private int id;
    private int userId;
    private Timestamp createAt;

    public Order(int id, int userId, Timestamp createAt) {
        this.id = id;
        this.userId = userId;
        this.createAt = createAt;
    }

    public int getId() {
        return id;
    }
    public int getUserId() {
        return userId;
    }
}
