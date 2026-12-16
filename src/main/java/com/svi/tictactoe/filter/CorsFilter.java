package com.svi.tictactoe.filter;

import javax.annotation.PostConstruct;
import javax.annotation.Priority;
import javax.annotation.Resource;
import javax.ws.rs.HttpMethod;
import javax.ws.rs.Priorities;
import javax.ws.rs.container.ContainerRequestContext;
import javax.ws.rs.container.ContainerRequestFilter;
import javax.ws.rs.container.ContainerResponseContext;
import javax.ws.rs.container.ContainerResponseFilter;
import javax.ws.rs.core.Response;
import javax.ws.rs.ext.Provider;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * Allows only the configured origins to call this service from another origin.
 * The origins come from the {@code cors.allowed.origins} environment entry.
 */
@Provider
@Priority(Priorities.HEADER_DECORATOR)
public class CorsFilter implements ContainerRequestFilter, ContainerResponseFilter {

    private static final String ORIGIN_HEADER = "Origin";
    private static final String ALLOW_METHODS = "GET, POST, OPTIONS";
    private static final String ALLOW_HEADERS = "Content-Type, Accept";
    private static final String DEFAULT_ALLOWED_ORIGINS =
            "http://localhost:8080";

    @Resource(lookup = "java:comp/env/cors.allowed.origins")
    private String configuredOrigins;

    private Set<String> allowedOrigins;

    @PostConstruct
    void init() {
        String origins = DEFAULT_ALLOWED_ORIGINS;

        if (configuredOrigins != null && !configuredOrigins.trim().isEmpty()) {
            origins = configuredOrigins;
        }

        allowedOrigins = Arrays.stream(origins.split(","))
                .map(String::trim)
                .filter(origin -> !origin.isEmpty() && !"*".equals(origin))
                .collect(Collectors.toCollection(LinkedHashSet::new));
    }

    private Set<String> allowedOrigins() {
        if (allowedOrigins == null) {
            init();
        }
        return allowedOrigins;
    }

    private boolean isAllowed(String origin) {
        return origin != null && allowedOrigins().contains(origin);
    }

    @Override
    public void filter(ContainerRequestContext requestContext) {
        if (!HttpMethod.OPTIONS.equals(requestContext.getMethod())) {
            return;
        }

        String origin = requestContext.getHeaderString(ORIGIN_HEADER);
        if (origin == null) {
            return;
        }

        if (!isAllowed(origin)) {
            requestContext.abortWith(Response.status(Response.Status.FORBIDDEN).build());
            return;
        }

        requestContext.abortWith(Response.ok()
                .header("Access-Control-Allow-Origin", origin)
                .header("Access-Control-Allow-Methods", ALLOW_METHODS)
                .header("Access-Control-Allow-Headers", ALLOW_HEADERS)
                .header("Access-Control-Max-Age", "3600")
                .header("Vary", ORIGIN_HEADER)
                .build());
    }

    @Override
    public void filter(ContainerRequestContext requestContext,
                       ContainerResponseContext responseContext) {
        String origin = requestContext.getHeaderString(ORIGIN_HEADER);
        if (!isAllowed(origin)) {
            return;
        }

        responseContext.getHeaders().putSingle("Access-Control-Allow-Origin", origin);
        responseContext.getHeaders().putSingle("Access-Control-Allow-Methods", ALLOW_METHODS);
        responseContext.getHeaders().putSingle("Access-Control-Allow-Headers", ALLOW_HEADERS);
        responseContext.getHeaders().putSingle("Vary", ORIGIN_HEADER);
    }
}
