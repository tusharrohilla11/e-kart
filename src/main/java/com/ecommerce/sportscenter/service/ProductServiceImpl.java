package com.ecommerce.sportscenter.service;

import com.ecommerce.sportscenter.entity.Product;
import com.ecommerce.sportscenter.exceptions.ProductNotFoundException;
import com.ecommerce.sportscenter.model.ProductResponse;
import com.ecommerce.sportscenter.repository.ProductRepository;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Log4j2
public class ProductServiceImpl implements ProductService{
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public ProductResponse getProductById(Integer productId) {
        log.info("fetching Product by Id: {}", productId);
        Product product = productRepository.findById(productId)
                .orElseThrow(()->new ProductNotFoundException("Product doesn't exist"));
        //now convert the Product to Product Response
        ProductResponse productResponse = convertToProductResponse(product);
        log.info("Fetched Product by Product Id: {}", productId);
        return productResponse;
    }

    //NOTE-> WE ARE USING MAPS FOR ONLY LIST OF OBJECTS NOT FOR SINGLE OBJECTS I.E WITH STREAMS
    @Override
    public List<ProductResponse> getProducts() {
        log.info("Fetching all products from product repository");

        List<Product>productList =  productRepository.findAll();
        List<ProductResponse> productResponseList = productList.stream()
            .map(this::convertToProductResponse)
            .collect(Collectors.toList());

        log.info("After mapping , fetched all products");
        return productResponseList;

    }

//    NOTE-> WE WRITE PRIVATE MESSAGES AT THE END AS THE GENERAL PRACTICE
    private ProductResponse convertToProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .pictureUrl(product.getPictureUrl())
                .productbrand(product.getBrand())
                .type(product.getType())
                .build();
    }
}