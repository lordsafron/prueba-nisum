package com.hm.pruebanisum.app.util;

import com.hm.pruebanisum.app.config.JwtBeanConfig;
import com.hm.pruebanisum.app.exceptions.TokenDecodeException;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.util.Date;

@Component
@RequiredArgsConstructor
public class JWTTokenManager {

    private final JwtBeanConfig config;

    public String createJWT(String id, String issuer, String subject) {
        var now = Instant.now();

        var builder = Jwts.builder()
                .id(id)
                .issuedAt(Date.from(now))
                .subject(subject)
                .issuer(issuer)
                .signWith(signingKey(), Jwts.SIG.HS256);

        var expiryTime = Long.parseLong(config.expiryTime());
        if (expiryTime >= 0) {
            builder.expiration(Date.from(addSeconds(now, expiryTime)));
        }

        return builder.compact();
    }

    public Claims decodeJWT(String jwt) {
        try {
            return Jwts.parser()
                    .verifyWith(signingKey())
                    .build()
                    .parseSignedClaims(jwt.split(" ")[1])
                    .getPayload();
        } catch (ExpiredJwtException _) {
            throw new TokenDecodeException("token expirado");
        } catch (Exception _) {
            throw new TokenDecodeException("token no válido");
        }
    }

    public Instant addSeconds(Instant instant, long seconds) {
        return instant.plusSeconds(seconds);
    }

    private SecretKey signingKey() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(config.secretKey()));
    }

}
