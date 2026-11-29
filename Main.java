public class Main {
    public static void main(String[] args) {

        ProductDAO dao = new ProductDAO();

        Product p = new Product(
            101, "Laptop", "Electronics", 50000, 8
        );

        dao.addProduct(p);

        System.out.println("All Products:");
        dao.viewProducts();

        System.out.println("Search Product:");
        dao.searchProduct(101);

        p.setPrice(48000);
        p.setStockQuantity(4);
        dao.updateProduct(p);

        System.out.println("Low Stock Products:");
        dao.lowStockProducts(5);

        dao.deleteProduct(101);
    }
}