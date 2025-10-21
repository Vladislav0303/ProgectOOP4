import java.util.Scanner;

public class Client extends Admin {
    public String nameClient;
    private String password;
    Scanner scanner = new Scanner(System.in);

    public Client() {

    }
    void client() {
        System.out.println("Введіть ім'я: ");
        nameClient = scanner.nextLine();
        System.out.println("Введіть пароль: ");
        password = scanner.nextLine();
        setDatabase(nameClient + " " + password);
        if(nameClient.equals(NameAdmin)) {
            if(password.equals(getPasswordAdmin())) {
                System.out.println("Ви увійшли як Адмін");
                Admin admin = new Admin();
                admin.admin();
            } else {
                System.out.println("Пароль не вірний");
                client();
            }
        } else {
            System.out.println("Ви увійшли у систему");
            Product product = new Product();
            product.product();
        }
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
