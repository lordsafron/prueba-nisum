package com.hm.pruebanisum.app.util;

import com.hm.pruebanisum.app.config.JwtBeanConfig;
import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JWTTokenManagerTest {

    JwtBeanConfig config;
    JWTTokenManager jwtTokenManager;

    @BeforeEach
    void setUp() {
        config = new JwtBeanConfig("QJzx0QTSfOQOal8Hi2WLkZ9smB4pXEUW3JOSu6IkcDI=", "3600");
        jwtTokenManager = new JWTTokenManager(config);
    }

    @Test
    void testCreateJWT() {
        String id = UUID.randomUUID().toString();
        String issuer = "email@dominio.cl";
        String subject = "algo";

        String jwt = jwtTokenManager.createJWT(id, issuer, subject);

        assertTrue(jwt.length() > 0);
    }

    @Test
    void testDecodeJWT() {
        String id = UUID.randomUUID().toString();
        String issuer = "email@dominio.cl";
        String subject = "algo";

        String jwt = "Bearer ".concat(jwtTokenManager.createJWT(id, issuer, subject));

        assertTrue(jwt.length() > 0);


        Claims claims = jwtTokenManager.decodeJWT(jwt);

        assertEquals("email@dominio.cl", claims.get("iss"));


    }

    @Test
    void testDecodeJWT_InvalidToken() {
        String jwt = "";

        var exception =
                Assertions.assertThrows(Exception.class, () -> jwtTokenManager.decodeJWT(jwt));

        Assertions.assertTrue(exception.getMessage().contains("no válido"));
    }

    @Test
    void testAddSeconds() {
        var timeExp = 3600L;
        var now = Instant.now();

        var dateExp = jwtTokenManager.addSeconds(now, timeExp);

        assertNotEquals(dateExp, now);
        assertTrue(dateExp.isAfter(now));

    }


}