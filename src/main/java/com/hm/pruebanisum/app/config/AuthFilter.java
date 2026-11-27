package com.hm.pruebanisum.app.config;

import com.hm.pruebanisum.app.util.JWTTokenManager;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.core.annotation.Order;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@Order(1)
@RequiredArgsConstructor
public class AuthFilter implements Filter {

    private static final List<String> PUBLIC_PATHS = List.of("/user", "/swagger", "/api-docs");
    private static final List<String> PUBLIC_METHODS = List.of(HttpMethod.POST.name(), HttpMethod.GET.name());

    private final JWTTokenManager jwtTokenManager;
    private final ObjectMapper mapper;

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        var httpRequest = (HttpServletRequest) request;

        if (isPublicResource(httpRequest)) {
            log.info("metodo: {}", httpRequest.getMethod());
            chain.doFilter(request, response);
            return;
        }

        var token = httpRequest.getHeader(HttpHeaders.AUTHORIZATION);
        if (token == null) {
            writeError((HttpServletResponse) response, "Recurso no autorizado", HttpStatus.UNAUTHORIZED);
            return;
        }

        try {
            jwtTokenManager.decodeJWT(token);
        } catch (Exception ex) {
            writeError((HttpServletResponse) response, ex.getMessage(), HttpStatus.FORBIDDEN);
            return;
        }

        chain.doFilter(request, response);
    }

    private boolean isPublicResource(HttpServletRequest request) {
        var uri = request.getRequestURI();
        return uri != null
                && PUBLIC_PATHS.stream().anyMatch(uri::contains)
                && PUBLIC_METHODS.contains(request.getMethod());
    }

    private void writeError(HttpServletResponse response, String message, HttpStatus httpStatus) throws IOException {
        response.setStatus(httpStatus.value());
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);

        mapper.writeValue(response.getWriter(), Map.of("mensaje", message));
    }

}
