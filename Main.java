public class Main{
    public static void main(String[] args) {
        View vista = new View();
        AuthController controller = new AuthController(vista);

        controller.start();

        //User u = new User("gateto", "1234")
        // Admin a = new Admin("admin", "admin123");
        // RegularUser u = new RegularUser("user", "user123");
        // Guest g = new Guest("guest", "guest123");
        // System.out.println(u.getMenu());
        // System.out.println(a.getMenu());
        // System.out.println(g.getMenu());
    }
}