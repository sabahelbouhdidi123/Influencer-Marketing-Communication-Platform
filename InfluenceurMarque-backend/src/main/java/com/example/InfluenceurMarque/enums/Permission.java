package com.example.InfluenceurMarque.enums;


import lombok.Getter;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public enum Permission {
    INFLUENCER_READ_PROFILE("influencer:read:profile"),
    INFLUENCER_UPDATE_PROFILE("influencer:update:profile"),
    INFLUENCER_DELETE_PROFILE("influencer:delete:profile"),
    INFLUENCER_CREATE_PROFILE("influencer:create:profile"),
    PARTNER_READ_PROJECT("partner:read:project"),
    PARTNER_CREATE_PROJECT("partner:create:project"),
    PARTNER_UPDATE_PROJECT("partner:update:project"),
    PARTNER_DELETE_PROJECT("partner:delete:project"),
    MESSAGE_SEND("message:send"),
    MESSAGE_READ("message:read"),
    MESSAGE_DELETE("message:delete"),
    CONTRACT_CREATE("contract:create"),
    CONTRACT_READ("contract:read"),
    CONTRACT_UPDATE("contract:update"),
    CONTRACT_DELETE("contract:delete");

    ;

    @Getter
    private final String permission;
}