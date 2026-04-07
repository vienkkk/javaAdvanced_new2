package entity;

public class User {
    private int id;;
    private String name;
// tạo construc rỗng để khi gọi new User()
// không có tham số ko bị lỗi
    public User(){};

    public User(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }
    public String getName() {
        return name;
    }
}
