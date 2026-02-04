package com.gigshift.allocation.shiftcatalog.security;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class CustomUserPrincipal {

    private final String userId;
    private final String role;
}
