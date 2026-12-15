package com.poorna.store_billing.service;


import com.poorna.store_billing.dto.request.ProductRequestDTO;
import com.poorna.store_billing.dto.request.ProductUpdateDTO;
import com.poorna.store_billing.dto.response.ProductResponseDTO;
import com.poorna.store_billing.exception.DuplicateSkuException;
import com.poorna.store_billing.model.Product;
import com.poorna.store_billing.repository.ProductRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository){
        this.productRepository = productRepository;
    }

    public ProductResponseDTO addProduct(ProductRequestDTO productRequestDTO){

        if (productRepository.existsBySku(productRequestDTO.getSku())) {
            throw new DuplicateSkuException("Product with this SKU already exists");
        }

        Product product = productRequestDTO.toProduct();

        return ProductResponseDTO.toResponseDTO(productRepository.save(product));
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

    public ProductResponseDTO updateProductById(Long id, ProductRequestDTO updatedProduct){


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

        return ProductResponseDTO.toResponseDTO(productRepository.save(existingProduct)) ;
    }

    public ProductResponseDTO patchProduct(Long id, ProductUpdateDTO productUpdateDTO) {

        Product product = productRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Product not found"));

        if(productUpdateDTO.getProductName() != null){
            product.setProductName(productUpdateDTO.getProductName());
        }
        if(productUpdateDTO.getDescription() != null){
            product.setDescription(productUpdateDTO.getDescription());
        }
        if(productUpdateDTO.getSku() != null){
            product.setSku(productUpdateDTO.getSku());
        }
        if(productUpdateDTO.getStockQuantity() != null){
            product.setStockQuantity(productUpdateDTO.getStockQuantity());
        }
        if(productUpdateDTO.getUnitPrice() != null){
            product.setUnitPrice(productUpdateDTO.getUnitPrice());
        }

        productRepository.save(product);

        return new ProductResponseDTO().toResponseDTO(product);
    }

    public List<ProductResponseDTO> findByProductNameContainingIgnoreCase(
            String incompleteProductName) {

        if (incompleteProductName == null ||
                incompleteProductName.isBlank() ||
                incompleteProductName.length() < 2) {
            return List.of();
        }

        Pageable pageable = PageRequest.of(
                0, 10, Sort.by("productName").ascending()
        );

        return productRepository
                .findByProductNameContainingIgnoreCase(
                        incompleteProductName, pageable)
                .stream()
                .map(ProductResponseDTO::toResponseDTO)
                .toList();
    }

}
