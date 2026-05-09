package cm.immo.common.exceptions;

/**
 * Exception levée lorsqu'une entité demandée n'existe pas en base de données.
 */
public class EntityNotFoundException extends BusinessException {

    public EntityNotFoundException(String entityName, Long id) {
        super("NOT_FOUND", entityName + " introuvable avec l'identifiant : " + id);
    }

    public EntityNotFoundException(String entityName, String field, String value) {
        super("NOT_FOUND", entityName + " introuvable pour " + field + " = " + value);
    }
}
