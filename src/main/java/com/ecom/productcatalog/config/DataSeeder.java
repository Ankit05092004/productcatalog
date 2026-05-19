package com.ecom.productcatalog.config;

import com.ecom.productcatalog.model.Category;
import com.ecom.productcatalog.model.Product;
import com.ecom.productcatalog.repository.CategoryRepository;
import com.ecom.productcatalog.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
@RequiredArgsConstructor
public class DataSeeder implements CommandLineRunner {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        productRepository.deleteAll();
        categoryRepository.deleteAll();
        Category electronics = new Category();
        electronics.setName("Electronics");
        Category clothing = new Category();
        clothing.setName("Clothing");
        Category home = new Category();
        home.setName("Home and Kitchen");
        categoryRepository.saveAll(Arrays.asList(electronics, clothing, home));

        Product phone = new Product();
        phone.setName("Smartphone");
        phone.setDescription("Latest model with advanced features");
        phone.setImageUrl("https://via.placeholder.com/300?text=Smartphone");
        phone.setPrice(699.99);
        phone.setCategory(electronics);
        productRepository.save(phone);
        Product jacket = new Product();
        jacket.setName("Leather Jacket");
        jacket.setDescription("Stylish and durable leather jacket");
        jacket.setImageUrl("https://via.placeholder.com/300?text=Jacket");
        jacket.setPrice(199.99);
        jacket.setCategory(clothing);
        productRepository.save(jacket);

        Product blender = new Product();
        blender.setName("Blender");
        blender.setDescription("High-speed blender for smoothies and soups");
        blender.setImageUrl("https://via.placeholder.com/300?text=Blender");
        blender.setPrice(89.99);
        blender.setCategory(home);
        productRepository.save(blender);
        Product vacuum = new Product();
        vacuum.setName("Vacuum Cleaner");
        vacuum.setDescription("Powerful vacuum cleaner for efficient cleaning");
        vacuum.setImageUrl("https://via.placeholder.com/300?text=Vacuum");
        vacuum.setPrice(149.99);
        vacuum.setCategory(home);
        productRepository.save(vacuum);
    }
}