package com.mixa.ecommerce.controller;

import com.mixa.ecommerce.model.Product;
import com.mixa.ecommerce.service.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/products") // http://localhost:8080/api/products
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }

    @GetMapping(path = "/{productId}")
    public Product getProductById (@PathVariable Long productId) {
        return productService.getProductById(productId);
    }

    @PostMapping
    public Product addProduct(@RequestBody Product product){
        return productService.addProduct(product);
    }

    @DeleteMapping("/{productId}")
    public Product deleteProduct(@PathVariable Long productId) {
        return productService.deleteProductById(productId);
    }

    @PutMapping("/{productId}")
    public Product updateProduct(@PathVariable Long productId,
                                 @RequestBody Product productUpdates){
        return productService.updateProductById(productId, productUpdates);
    }

}