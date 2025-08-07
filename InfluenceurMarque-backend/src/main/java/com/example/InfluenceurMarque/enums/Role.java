package com.example.InfluenceurMarque.enums;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@RequiredArgsConstructor
public enum Role {

    USER(Collections.emptySet()),
    INFLUENCER(
            Set.of(
                    Permission.INFLUENCER_READ_PROFILE,
                    Permission.INFLUENCER_UPDATE_PROFILE,
                    Permission.INFLUENCER_CREATE_PROFILE,
                    Permission.MESSAGE_SEND,
                    Permission.MESSAGE_READ,
                    Permission.CONTRACT_READ
            )
    ),
    PARTNER(
            Set.of(
                    Permission.PARTNER_READ_PROJECT,
                    Permission.PARTNER_CREATE_PROJECT,
                    Permission.PARTNER_UPDATE_PROJECT,
                    Permission.PARTNER_DELETE_PROJECT,
                    Permission.MESSAGE_SEND,
                    Permission.MESSAGE_READ,
                    Permission.CONTRACT_CREATE,
                    Permission.CONTRACT_READ,
                    Permission.CONTRACT_UPDATE
            )
    ),
    ADMIN(
            Set.of(
                    Permission.INFLUENCER_READ_PROFILE,
                    Permission.INFLUENCER_UPDATE_PROFILE,
                    Permission.INFLUENCER_DELETE_PROFILE,
                    Permission.PARTNER_READ_PROJECT,
                    Permission.PARTNER_CREATE_PROJECT,
                    Permission.PARTNER_UPDATE_PROJECT,
                    Permission.PARTNER_DELETE_PROJECT,
                    Permission.MESSAGE_SEND,
                    Permission.MESSAGE_READ,
                    Permission.MESSAGE_DELETE,
                    Permission.CONTRACT_CREATE,
                    Permission.CONTRACT_READ,
                    Permission.CONTRACT_UPDATE,
                    Permission.CONTRACT_DELETE
            )
    );

    @Getter
    private final Set<Permission> permissions;

    public List<SimpleGrantedAuthority> getAuthorities() {
        var authorities = getPermissions()
                .stream()
                .map(permission -> new SimpleGrantedAuthority(permission.getPermission()))
                .collect(Collectors.toList());
        authorities.add(new SimpleGrantedAuthority("ROLE_" + this.name()));
        return authorities;
    }
}
