package com.app.ecommerce.service;

import java.util.List;
import com.app.ecommerce.entity.Product;

public interface ProductService {

    Product addProduct(Product product);

    Product updateProduct(Long id, Product product);

    Product getProductById(Long id);

    List<Product> getAllProducts();

    void deleteProduct(Long id);
}
