package com.hm.pruebanisum.app.config;

import com.hm.pruebanisum.app.util.JWTTokenManager;
import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.context.annotation.Bean;

@TestConfiguration
public class BeanConfiguration {

    @Bean
    public JWTTokenManager jwtTokenManager() {
        return new JWTTokenManager(new JwtBeanConfig("QJzx0QTSfOQOal8Hi2WLkZ9smB4pXEUW3JOSu6IkcDI=", "3600"));
    }

}
