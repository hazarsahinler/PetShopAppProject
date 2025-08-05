package com.petshop.PetShopApp.config;


import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.security.web.authentication.SimpleUrlAuthenticationSuccessHandler;
import org.springframework.stereotype.Component; // BU IMPORT'U EKLE

import java.io.IOException;
import java.util.Collection;

@Component // BU NOTASYONU EKLE
public class CustomAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        // ... (metodun geri kalanı aynı) ...
        String targetUrl = determineTargetUrl(authentication.getAuthorities());

        if (response.isCommitted()) {
            return;
        }

        new SimpleUrlAuthenticationSuccessHandler(targetUrl).onAuthenticationSuccess(request, response, authentication);
    }

    protected String determineTargetUrl(Collection<? extends GrantedAuthority> authorities) {
        boolean isAdmin = authorities.stream()
                .anyMatch(grantedAuthority -> grantedAuthority.getAuthority().equals("ROLE_ADMIN"));

        if (isAdmin) {
            return "/admin";
        } else {
            return "/";
        }
    }
}