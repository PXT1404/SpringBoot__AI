import java.util.HashSet;
import java.util.Set;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Product p1 = new Product(1L, "Laptop");
        Product p2 = new Product(1L, "Laptop");

        Set<Product> products = new HashSet<>();

        products.add(p1);
        products.add(p2);

        System.out.println(products.size());
    }
}