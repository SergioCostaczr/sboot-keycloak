package com.github.sergiocostaczr.sbootkeycloak.config;

import org.springframework.core.convert.converter.Converter; // conversor padrão do spring
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class KeycloakResourceRoleConverter implements Converter<Jwt, Collection<GrantedAuthority>> {

    private final String clientId;

    public KeycloakResourceRoleConverter(String clientId) {
        this.clientId = clientId;
    }

    @Override
    public Collection<GrantedAuthority> convert(Jwt jwt) {
        // todos os resource_access
        Map<String, Object> resourceAccess = jwt.getClaimAsMap("resource_access");

        if (resourceAccess == null || !resourceAccess.containsKey(clientId)) return Collections.emptyList();

        // somente o do que definimos no clientId
        Map<String,Object> clientResource = (Map<String, Object>) resourceAccess.get(clientId);

        Collection<String> roles = (Collection<String>) clientResource.get("roles");

        return roles.stream()
                .map(role-> new SimpleGrantedAuthority("ROLE_" + role))
                .collect(Collectors.toList());
    }
}
