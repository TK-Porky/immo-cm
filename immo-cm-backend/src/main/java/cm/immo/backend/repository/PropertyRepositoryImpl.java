package cm.immo.backend.repository;

import cm.immo.backend.entity.Property;
import cm.immo.common.enums.PropertyStatus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import java.util.List;
import java.util.Optional;

@ApplicationScoped
public class PropertyRepositoryImpl implements PropertyRepository {

    @PersistenceContext(unitName = "immoCmPU")
    private EntityManager em;

    @Override
    public Property save(Property p) {
        if (p.getId() == null) {
            em.persist(p);
            return p;
        }
        return em.merge(p);
    }

    @Override
    public Optional<Property> findById(Long id) {
        return Optional.ofNullable(em.find(Property.class, id));
    }

    @Override
    public List<Property> findAll() {
        return em.createNamedQuery(Property.FIND_ALL, Property.class).getResultList();
    }

    @Override
    public List<Property> findAll(int page, int pageSize) {
        return em.createNamedQuery(Property.FIND_ALL, Property.class)
                .setFirstResult(page * pageSize)
                .setMaxResults(pageSize)
                .getResultList();
    }

    @Override
    public List<Property> findByCity(String city) {
        return em.createNamedQuery(Property.FIND_BY_CITY, Property.class)
                .setParameter("city", city).getResultList();
    }

    @Override
    public List<Property> findByStatus(PropertyStatus status) {
        return em.createNamedQuery(Property.FIND_BY_STATUS, Property.class)
                .setParameter("status", status).getResultList();
    }

    @Override
    public void delete(Property p) {
        em.remove(em.contains(p) ? p : em.merge(p));
    }

    @Override
    public long count() {
        return em.createNamedQuery(Property.COUNT_ALL, Long.class).getSingleResult();
    }
}
