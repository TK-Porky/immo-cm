package cm.immo.backend.config;

import jakarta.annotation.security.DeclareRoles;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.security.enterprise.authentication.mechanism.http.BasicAuthenticationMechanismDefinition;
import jakarta.security.enterprise.identitystore.DatabaseIdentityStoreDefinition;
import jakarta.security.enterprise.identitystore.Pbkdf2PasswordHash;

/**
 * Configuration Jakarta Security.
 *
 * Définit :
 *   - Authentification HTTP Basic (adaptable en Form/JWT ultérieurement)
 *   - Identity store en base de données (table app_users / app_user_roles)
 *   - Hachage PBKDF2 des mots de passe
 *   - Rôles applicatifs : ADMIN, AGENT, CLIENT
 *
 * ⚠ En production, remplacer BasicAuthenticationMechanismDefinition par
 *   un mécanisme Form-based ou JWT.
 */
@BasicAuthenticationMechanismDefinition(realmName = "ImmoCM")
@DatabaseIdentityStoreDefinition(
        dataSourceLookup = "java:app/jdbc/ImmoCmDS",
        callerQuery      = "SELECT password FROM app_users WHERE username = ?",
        groupsQuery      = "SELECT role_name FROM app_user_roles WHERE username = ?",
        hashAlgorithm    = Pbkdf2PasswordHash.class,
        hashAlgorithmParameters = {
                "Pbkdf2PasswordHash.Iterations=210000",
                "Pbkdf2PasswordHash.Algorithm=PBKDF2WithHmacSHA512",
                "Pbkdf2PasswordHash.SaltSizeBytes=32"
        }
)
@DeclareRoles({"ADMIN", "AGENT", "CLIENT"})
@ApplicationScoped
public class SecurityConfig {
    // Configuration déclarative — pas de logique impérative nécessaire.
}
