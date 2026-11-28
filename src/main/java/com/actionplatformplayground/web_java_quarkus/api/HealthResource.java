package com.actionplatformplayground.web_java_quarkus.api;

import com.actionplatformplayground.web_java_quarkus.Version;
import com.actionplatformplayground.web_java_quarkus.dto.Health;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

/** Health. Every API exposes it at the root. */
@Path("/health")
@Produces(MediaType.APPLICATION_JSON)
public class HealthResource {
    @GET
    public Health health() {
        return new Health("ok", Version.VERSION);
    }
}
