package com.ecommerce.project.service;

import com.ecommerce.project.payload.ProductDTO;
import com.ecommerce.project.payload.ProductResponse;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

// Service contract for product operations.
public interface ProductService {

    //Creates a new product
    ProductDTO addProduct(Long categoryId, ProductDTO product);

    //Returns paginated product list
    ProductResponse getAllProducts(Integer pageNumber,
                                   Integer pageSize,
                                   String sortBy,
                                   String sortOrder);

    //Returns products by category
    ProductResponse searchByCategory(Long categoryId,
                                     Integer pageNumber,
                                     Integer pageSize,
                                     String sortBy,
                                     String sortOrder);

    ProductResponse searchProductByKeyword(String keyword, Integer pageNumber, Integer pageSize, String sortBy, String sortOrder);

    ProductDTO updateProduct(Long productId, ProductDTO product);

    ProductDTO deleteProduct(Long productId);

    ProductDTO updateProductImage(Long productId, MultipartFile image) throws IOException;
}
