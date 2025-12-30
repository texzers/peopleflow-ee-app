package com.texezer.PeopleFlow.HelperClass;


import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public final class SecurityUtil {

    private SecurityUtil() {} // prevent instantiation

    public static String getCurrentUser() {
        Authentication auth =
                SecurityContextHolder.getContext().getAuthentication();

        return (auth != null && auth.isAuthenticated())
                ? auth.getName()
                : "SYSTEM";
    }
}

