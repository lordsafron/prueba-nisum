package com.hm.pruebanisum.app.services;

import com.hm.pruebanisum.app.models.entities.OauthAccessToken;

public interface IOauthAccessTokenService {
    OauthAccessToken save(OauthAccessToken oauthAccessToken);
}
