package model;

public class Users {
    private int users_id;
    private String users_name;
    private String users_mail;
    private String users_phone;
    private String users_address;
    private String users_password;
    private int role;

    // Constructors
    public Users() {
    }

    public Users(int users_id, String users_name, String users_mail, String users_phone, String users_address, String users_password, int role) {
        this.users_id = users_id;
        this.users_name = users_name;
        this.users_mail = users_mail;
        this.users_phone = users_phone;
        this.users_address = users_address;
        this.users_password = users_password;
        this.role = role;
    }

    // Getters and Setters (you can auto-generate these in your IDE)
    public int getUsers_id() { return users_id; }
    public void setUsers_id(int users_id) { this.users_id = users_id; }

    public String getUsers_name() { return users_name; }
    public void setUsers_name(String users_name) { this.users_name = users_name; }

    public String getUsers_mail() { return users_mail; }
    public void setUsers_mail(String users_mail) { this.users_mail = users_mail; }

    public String getUsers_phone() { return users_phone; }
    public void setUsers_phone(String users_phone) { this.users_phone = users_phone; }

    public String getUsers_address() { return users_address; }
    public void setUsers_address(String users_address) { this.users_address = users_address; }

    public String getUsers_password() { return users_password; }
    public void setUsers_password(String users_password) { this.users_password = users_password; }

    public int getRole() { return role; }
    public void setRole(int role) { this.role = role; }
}
