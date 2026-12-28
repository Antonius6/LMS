package org.route.lms.common.security;

import lombok.RequiredArgsConstructor;
import org.jspecify.annotations.Nullable;
import org.route.lms.user.entity.User;
import org.route.lms.user.enums.Role;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import tools.jackson.dataformat.yaml.util.StringQuotingChecker;

import java.util.Collection;
import java.util.List;



public class CustomerUserDetails implements UserDetails {

       private final String email;
       private final String password;
       private final Collection<? extends GrantedAuthority> authorities;


       public CustomerUserDetails(User user) {
           this.email = user.getEmail();
           this.password = user.getPassword();


           this.authorities = List.of(
                   new SimpleGrantedAuthority(

                           "ROLE_" + user.getRole().name()
                   )
           );
       }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    @Override
    public @Nullable String getPassword() {
        return password;
    }

    @Override
    public String getUsername() {
        return email;
    }
}
