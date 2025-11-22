import java.util.Scanner;

public class Program {
    private User[] dataBase = new User[100];
    private int countUsers;

    public Program() {
        this.dataBase[0] = new User("admin", "1", "ADMIN");
        this.dataBase[1] = new User("Malik", "41424", "USER");
        this.dataBase[2] = new User("Arina", "77777", "USER");
        this.dataBase[3] = new User("Sasha", "12345", "USER");
        this.countUsers = 4;
    }

    public void run() {
        User user = this.signIn();
        (new Work(user)).showMenu();
    }

    public User signIn() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите логин: ");
        String login = scanner.nextLine();
        System.out.println("Введите пароль: ");
        String password = scanner.nextLine();
        User user = this.checkUser(login, password);
        return user;
    }

    public User checkUser(String login, String password) {
        for(int i = 0; i < this.countUsers; ++i) {
            if (login.equals(this.dataBase[i].getLogin()) && password.equals(this.dataBase[i].getPassword())) {
                return this.dataBase[i];
            }
        }

        System.out.println("Неверный логин/пароль. Повторите попытку.");
        return this.signIn();
    }
}
