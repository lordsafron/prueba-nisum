package com.hm.pruebanisum.app.models.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper=false)
@Table(name = "oauth_access_token")
public class OauthAccessToken extends AuditEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long tokenId;
    @Column(length = 6000)
    private String token;
    @Column(name = "authentication_id")
    private String authenticationId;

    public boolean validateToken(OauthAccessToken oauthAccessToken) {
        return LocalDateTime.now().plusHours(-1).isBefore(super.getCreatedAt());
    }

}
