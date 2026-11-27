package com.zomato.CustomAuthentication;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;

import java.util.Collection;

@SuppressWarnings("serial")
public class CustomAuthenticationToken extends UsernamePasswordAuthenticationToken {

    private final String customField;

    public CustomAuthenticationToken(Object principal, Object credentials,
                                     Collection<? extends GrantedAuthority> authorities,
                                     String customField) {
        super(principal, credentials, authorities);
        this.customField = customField;
    }
    
 
    public String getCustomField() {
        return customField;
    }
}
