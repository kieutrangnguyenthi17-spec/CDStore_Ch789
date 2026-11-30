package murach.data;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletContext;

import murach.business.Product;

public class ProductIO {
    public static List<Product> getProducts(ServletContext context)
            throws IOException {
        List<Product> products = new ArrayList<>();
        InputStream input = context.getResourceAsStream("/WEB-INF/products.txt");
        if (input == null) {
            throw new IOException("Cannot find products.txt");
        }
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(input, StandardCharsets.UTF_8))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split("\\|", 3);
                if (data.length == 3) {
                    String id = data[0].trim();
                    String description = data[1].trim();
                    double price = Double.parseDouble(data[2].trim());
                    Product product = new Product(id, description, price);
                    products.add(product);
                }
            }
        }
        return products;
    }
}
