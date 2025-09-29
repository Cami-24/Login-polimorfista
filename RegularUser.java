public class RegularUser extends User{
    public RegularUser(String username, String password) {
        super(username, password);
    }

    @Override
    public String getMenu() {
        return """
        ---- User Menu ----
        1. Reporte Ventas
        2. Rporte Compras
        3. Salir
        """;
    }
}