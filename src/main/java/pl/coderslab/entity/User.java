
package pl.coderslab.entity;

public class User {
    private int id;
    private String username;
    private String email;
    private String password;

    // Konstruktor bez parametrů
    public User() {
    }

    // Konstruktor se všemi parametry (kromě id)
    public User(String username, String email, String password) {
        this.id = 0; // pokud není uložen v DB
        this.username = username;
        this.email = email;
        this.password = password;
    }

    // Getter a setter pro id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getter a setter pro username
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // Getter a setter pro email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Getter a setter pro password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // toString metoda
    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", email='" + email + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
