import java.sql.*;

public class ProductDAO implements ProductOperations {

    public void addProduct(Product p) {
        String sql = "INSERT INTO products VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, p.getProductId());
            ps.setString(2, p.getProductName());
            ps.setString(3, p.getCategory());
            ps.setDouble(4, p.getPrice());
            ps.setInt(5, p.getStockQuantity());

            ps.executeUpdate();
            System.out.println("Product added successfully");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void viewProducts() {
        display("SELECT * FROM products");
    }

    public void searchProduct(int id) {
        String sql = "SELECT * FROM products WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    printProduct(rs);
                } else {
                    System.out.println("Product not found");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void updateProduct(Product p) {
        String sql = "UPDATE products SET productName = ?, " +
                     "category = ?, price = ?, stockQuantity = ? " +
                     "WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, p.getProductName());
            ps.setString(2, p.getCategory());
            ps.setDouble(3, p.getPrice());
            ps.setInt(4, p.getStockQuantity());
            ps.setInt(5, p.getProductId());

            System.out.println(ps.executeUpdate() > 0
                ? "Product updated successfully"
                : "Product not found or unchanged");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void deleteProduct(int id) {
        String sql = "DELETE FROM products WHERE productId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            System.out.println(ps.executeUpdate() > 0
                ? "Product deleted successfully"
                : "Product not found");

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    public void lowStockProducts(int limit) {
        String sql = "SELECT * FROM products WHERE stockQuantity < ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, limit);

            try (ResultSet rs = ps.executeQuery()) {
                boolean found = false;

                while (rs.next()) {
                    printProduct(rs);
                    found = true;
                }

                if (!found) {
                    System.out.println("No low-stock products");
                }
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void display(String sql) {
        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            boolean found = false;

            while (rs.next()) {
                printProduct(rs);
                found = true;
            }

            if (!found) {
                System.out.println("No products found");
            }

        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void printProduct(ResultSet rs) throws SQLException {
        System.out.println("ID: " + rs.getInt("productId"));
        System.out.println("Name: " + rs.getString("productName"));
        System.out.println("Category: " + rs.getString("category"));
        System.out.println("Price: " + rs.getDouble("price"));
        System.out.println("Stock: " + rs.getInt("stockQuantity"));
        System.out.println("--------------------");
    }
}