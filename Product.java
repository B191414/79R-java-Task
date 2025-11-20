package TASK1;

public class Product {
    String productName;
    String productId;
    double productPrice;
    public void addProductDetails(String name, String id, double price)
    {
        this.productName=name;
        this.productId=id;
        this.productPrice=price;
    }
    public String displayDetails()
    {
        return "Product Name: " + productName + ", Product ID: " + productId + ", Product Price: " + productPrice;
    }

    public static void main(String args[])
    {
        Product product=new Product();
        product.addProductDetails("Laptop", "LP1001", 799.99);
        System.out.println(product.displayDetails());
    }
}
