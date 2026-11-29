public interface ProductOperations {
    void addProduct(Product p);
    void viewProducts();
    void searchProduct(int id);
    void updateProduct(Product p);
    void deleteProduct(int id);
    void lowStockProducts(int limit);
}