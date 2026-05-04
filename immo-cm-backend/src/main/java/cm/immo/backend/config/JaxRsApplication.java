package cm.immo.backend.config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

/** JAX-RS entry point — all resources accessible under /api/* */
@ApplicationPath("/api")
public class JaxRsApplication extends Application {}
