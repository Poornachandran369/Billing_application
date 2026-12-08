package com.poorna.store_billing.service;

import com.poorna.store_billing.dto.request.ProductRequestDTO;
import com.poorna.store_billing.dto.response.ProductResponseDTO;
import com.poorna.store_billing.model.Product;
import com.poorna.store_billing.repository.ProductRepository;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public Product addProduct(ProductRequestDTO productRequestDTO){

        Product product = productRequestDTO.toProduct();



        return productRepository.save(product);
    }

    public ProductResponseDTO getProductById(Long id){
        Product product = productRepository.findById(id)
                .orElseThrow( () -> new RuntimeException("Product not found"));

        return ProductResponseDTO.toResponseDTO(product);
    }

    public List<ProductResponseDTO> getProducts(){

        return productRepository.findAll()
                .stream()
                .map(ProductResponseDTO :: toResponseDTO)
                .toList();
    }

    public String deleteProductById(Long id ){

        Product product = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        product.setActive(false);

        productRepository.save(product);

        return "Deleted successfully";
    }

    public Product updateProductById(Long id, ProductRequestDTO updatedProduct){


        Product existingProduct = productRepository.findById(id).
                orElseThrow( () -> new RuntimeException("Product not found"));
        if(!existingProduct.getActive()) {
            throw new RuntimeException("Porduct id inactive");
        }
        existingProduct.setDescription(updatedProduct.getDescription());
        existingProduct.setProductName(updatedProduct.getProductName());
        existingProduct.setSku(updatedProduct.getSku());
        existingProduct.setStockQuantity(updatedProduct.getStockQuantity());
        existingProduct.setUnitPrice(updatedProduct.getUnitPrice());

        return productRepository.save(existingProduct);
    }
}
