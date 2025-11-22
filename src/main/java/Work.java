public class Work {
    private User user;

    public Work(User user) {
        this.user = user;
    }

    private void showAdminMenu() {
        System.out.println("Панель админа");
    }

    private void showUserMenu() {
        System.out.println("Панель пользователя");
    }

    public void showMenu() {
        switch (this.user.getRole()) {
            case "ADMIN" -> this.showAdminMenu();
            case "USER" -> this.showUserMenu();
        }

    }
}
