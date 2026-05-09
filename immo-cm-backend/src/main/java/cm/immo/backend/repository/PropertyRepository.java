package cm.immo.backend.repository;

import cm.immo.backend.entity.Property;
import cm.immo.common.enums.PropertyStatus;
import java.util.List;
import java.util.Optional;

/** Contrat d'accès aux données pour les biens immobiliers. */
public interface PropertyRepository {
    Property save(Property property);
    Optional<Property> findById(Long id);
    List<Property> findAll();
    List<Property> findAll(int page, int pageSize);
    List<Property> findByCity(String city);
    List<Property> findByStatus(PropertyStatus status);
    void delete(Property property);
    long count();
}
