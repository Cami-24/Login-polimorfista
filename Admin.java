public class Admin extends User{
    public Admin(String username, String password) {
        super(username, password);
    }
    
    @Override
    public String getMenu() {
        return """
        ---- Admin Menu ----
        1. Reporte Ventas
        2. Reporte Compras
        3. Generate Reports
        4. Logout
        """;
    }
} 