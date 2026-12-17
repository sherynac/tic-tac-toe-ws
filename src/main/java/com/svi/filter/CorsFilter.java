package com.svi.filter;

import javax.annotation.Priority;
import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.ws.rs.HttpMethod;
import javax.ws.rs.Priorities;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.container.PreMatching;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.Provider;
import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;

@Provider
@PreMatching
@Priority(Priorities.HEADER_DECORATOR)
public class CorsFilter implements ContainerRequestFilter, ContainerResponseFilter {

    private static final String ORIGIN_HEADER = "Origin";
    private static final String ALLOW_METHODS = "GET, POST, OPTIONS";
    private static final String ALLOW_HEADERS = "Content-Type, Accept";
    private static final String DEFAULT_ALLOWED_ORIGINS =
            "http://127.0.0.1:5500,http://localhost:5500";

    private final Set<String> allowedOrigins = loadAllowedOrigins();

    private static Set<String> loadAllowedOrigins() {
        String origins = DEFAULT_ALLOWED_ORIGINS;
        try {
            String configured = InitialContext.doLookup("java:comp/env/cors.allowed.origins");
            if (configured != null && !configured.trim().isEmpty()) {
                origins = configured;
            }
        } catch (NamingException e) {
            // Not configured; use the defaults.
        }

        return Arrays.stream(origins.split(","))
                .map(String::trim)
                .filter(origin -> !origin.isEmpty() && !"*".equals(origin))
                .collect(Collectors.toSet());
    }

    private boolean isAllowed(String origin) {
        return origin != null && allowedOrigins.contains(origin);
    }

    @Override
    public void filter(ContainerRequestContext request) {
        String origin = request.getHeaderString(ORIGIN_HEADER);
        if (origin == null || !HttpMethod.OPTIONS.equals(request.getMethod())) {
            return;
        }

        // The response filter below adds the CORS headers.
        Response.Status status = isAllowed(origin) ? Response.Status.OK : Response.Status.FORBIDDEN;
        request.abortWith(Response.status(status).build());
    }

    @Override
    public void filter(ContainerRequestContext request, ContainerResponseContext response) {
        String origin = request.getHeaderString(ORIGIN_HEADER);
        if (!isAllowed(origin)) {
            return;
        }

        response.getHeaders().putSingle("Access-Control-Allow-Origin", origin);
        response.getHeaders().putSingle("Access-Control-Allow-Methods", ALLOW_METHODS);
        response.getHeaders().putSingle("Access-Control-Allow-Headers", ALLOW_HEADERS);
        response.getHeaders().putSingle("Access-Control-Max-Age", "3600");
        response.getHeaders().add("Vary", ORIGIN_HEADER);
    }
}