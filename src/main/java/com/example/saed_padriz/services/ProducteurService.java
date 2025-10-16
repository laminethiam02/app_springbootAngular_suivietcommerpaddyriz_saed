package com.example.saed_padriz.services;
import com.example.saed_padriz.dtos.ProducteurDTO;
import java.util.List;

public interface ProducteurService {
    List<ProducteurDTO> getAllProducteurs();
    ProducteurDTO getProducteurById(Long id);
    ProducteurDTO createProducteur(ProducteurDTO producteurDTO);
    ProducteurDTO updateProducteur(Long id, ProducteurDTO producteurDTO);
    void deleteProducteur(Long id);
    List<ProducteurDTO> getProducteursByZone(Long zoneId);
    boolean producteurExists(String CIN);
    List<ProducteurDTO> searchProducteurs(String keyword);
}
