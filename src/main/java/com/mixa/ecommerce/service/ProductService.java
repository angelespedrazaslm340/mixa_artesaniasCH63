package com.mixa.ecommerce.service;

import com.mixa.ecommerce.model.Product;
import com.mixa.ecommerce.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository=productRepository;
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long Id){
        return productRepository.findById(Id)
                .orElseThrow(()-> new IllegalArgumentException("No existe un producto para ese ID"));
    }

    public Product addProduct(Product product){
        return productRepository.save(product);
    }

    public Product deleteProductById(Long id){
        // Inicializar la variable en null por precaución, revisar si existe, retornar excepción si no existe
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));
        // Existe producto para ese id. Almacenar exterior y temporalmente, eliminar.
        productRepository.deleteById(id);
        // Mostrar el producto almacenado temporalmente para desplegar que fue lo que se elimino
        //return tmp;
        return product;
    }

    public Product updateProductById(Long id, Product productUpdates){
        Product originalProduct = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Producto no encontrado"));

        if(productUpdates.getProductName() != null)
            originalProduct.setProductName(productUpdates.getProductName());

        if(productUpdates.getProductDescription() != null)
            originalProduct.setProductDescription(productUpdates.getProductDescription());

        if(productUpdates.getProductPrice() != null)
            originalProduct.setProductPrice(productUpdates.getProductPrice());

        if(productUpdates.getProductStock() != null)
            originalProduct.setProductStock(productUpdates.getProductStock());

        if(productUpdates.getProductSpecs() != null)
            originalProduct.setProductSpecs(productUpdates.getProductSpecs());

        if(productUpdates.getProductImgUrl() != null)
            originalProduct.setProductImgUrl(productUpdates.getProductImgUrl());

        if(productUpdates.getProductStatus() != null)
            originalProduct.setProductStatus(productUpdates.getProductStatus());

        return productRepository.save(originalProduct);
    }
}
