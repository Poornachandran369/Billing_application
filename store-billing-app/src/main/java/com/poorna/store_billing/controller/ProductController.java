package com.poorna.store_billing.controller;

import com.poorna.store_billing.dto.request.ProductRequestDTO;
import com.poorna.store_billing.dto.request.ProductUpdateDTO;
import com.poorna.store_billing.dto.response.ProductResponseDTO;
import com.poorna.store_billing.model.Product;
import com.poorna.store_billing.service.ProductService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@Valid
public class ProductController {

    private final ProductService productService;

    public ProductController ( ProductService productService){
        this.productService = productService;
    }

    @GetMapping("/{id}")
    public ProductResponseDTO getProductById( @PathVariable Long id) {
        return productService.getProductById(id);
    }

    @PostMapping
    public ProductResponseDTO addProduct(@RequestBody ProductRequestDTO productRequestDTO) {

        return productService.addProduct(productRequestDTO);
    }

    @PutMapping("/{id}")
    public ProductResponseDTO replaceProduct (
            @PathVariable Long id,
            @RequestBody ProductRequestDTO productRequestDTO){
        return  productService.updateProductById(id, productRequestDTO);
    }

    @PatchMapping("/{id}")
    public ProductResponseDTO patchProduct(@PathVariable Long id,
                                           @RequestBody ProductUpdateDTO productUpdateDTO){
        return productService.patchProduct(id, productUpdateDTO);
    }

    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id){
        return productService.deleteProductById(id);
    }

    @GetMapping
    public List<ProductResponseDTO> getAllProduct(){
        return productService.getProducts();
    }

    @GetMapping("/search/{incompleteProductName}")
    public List<ProductResponseDTO> searchByIncompleteProductName(@PathVariable String incompleteProductName){
        return productService.findByProductNameContainingIgnoreCase(incompleteProductName);
    }

}
