package io.mahmoud.model.enums;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;

public enum Roles {
    USER,
    ADMIN,
    MANAGER;

    public GrantedAuthority toCrandedAuthority(){
        return new SimpleGrantedAuthority("ROLE_" + this.name());
    }

}
