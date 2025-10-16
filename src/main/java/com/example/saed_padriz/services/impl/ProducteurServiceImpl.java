package com.example.saed_padriz.services.impl;
import com.example.saed_padriz.dtos.ProducteurDTO;
import com.example.saed_padriz.entities.Producteur;
import com.example.saed_padriz.entities.Zone;
import com.example.saed_padriz.repositories.ProducteurRepository;
import com.example.saed_padriz.repositories.ZoneRepository;
import com.example.saed_padriz.services.ProducteurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProducteurServiceImpl implements ProducteurService {

    @Autowired
    private ProducteurRepository producteurRepository;

    @Autowired
    private ZoneRepository zoneRepository;

    @Override
    public List<ProducteurDTO> getAllProducteurs() {
        return producteurRepository.findAll().stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public ProducteurDTO getProducteurById(Long id) {
        Producteur producteur = producteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producteur non trouvé avec id: " + id));
        return convertToDTO(producteur);
    }

    @Override
    public ProducteurDTO createProducteur(ProducteurDTO producteurDTO) {
        if (producteurExists(producteurDTO.getCIN())) {
            throw new RuntimeException("Un producteur avec ce CIN existe déjà");
        }

        Producteur producteur = new Producteur();
        producteur.setNom(producteurDTO.getNom());
        producteur.setPrenom(producteurDTO.getPrenom());
        producteur.setCIN(producteurDTO.getCIN());
        producteur.setLocalisation(producteurDTO.getLocalisation());

        if (producteurDTO.getZoneId() != null) {
            Zone zone = zoneRepository.findById(producteurDTO.getZoneId())
                    .orElseThrow(() -> new RuntimeException("Zone non trouvée avec id: " + producteurDTO.getZoneId()));
            producteur.setZone(zone);
        }

        Producteur savedProducteur = producteurRepository.save(producteur);
        return convertToDTO(savedProducteur);
    }

    @Override
    public ProducteurDTO updateProducteur(Long id, ProducteurDTO producteurDTO) {
        Producteur producteur = producteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producteur non trouvé avec id: " + id));

        if (!producteur.getCIN().equals(producteurDTO.getCIN()) && producteurExists(producteurDTO.getCIN())) {
            throw new RuntimeException("Un producteur avec ce CIN existe déjà");
        }

        producteur.setNom(producteurDTO.getNom());
        producteur.setPrenom(producteurDTO.getPrenom());
        producteur.setCIN(producteurDTO.getCIN());
        producteur.setLocalisation(producteurDTO.getLocalisation());

        if (producteurDTO.getZoneId() != null) {
            Zone zone = zoneRepository.findById(producteurDTO.getZoneId())
                    .orElseThrow(() -> new RuntimeException("Zone non trouvée avec id: " + producteurDTO.getZoneId()));
            producteur.setZone(zone);
        } else {
            producteur.setZone(null);
        }

        Producteur updatedProducteur = producteurRepository.save(producteur);
        return convertToDTO(updatedProducteur);
    }

    @Override
    public void deleteProducteur(Long id) {
        Producteur producteur = producteurRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Producteur non trouvé avec id: " + id));
        producteurRepository.delete(producteur);
    }

    @Override
    public List<ProducteurDTO> getProducteursByZone(Long zoneId) {
        return producteurRepository.findByZoneId(zoneId).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @Override
    public boolean producteurExists(String CIN) {
        return producteurRepository.existsByCIN(CIN);
    }

    @Override
    public List<ProducteurDTO> searchProducteurs(String keyword) {
        return producteurRepository.findByNomOrPrenomOrCINContaining(keyword).stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    private ProducteurDTO convertToDTO(Producteur producteur) {
        return new ProducteurDTO(
                producteur.getId(),
                producteur.getNom(),
                producteur.getPrenom(),
                producteur.getCIN(),
                producteur.getLocalisation(),
                producteur.getZone() != null ? producteur.getZone().getId() : null,
                producteur.getZone() != null ? producteur.getZone().getNom() : null
        );
    }
}
