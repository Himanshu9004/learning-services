package com.learning.auth.model.auth;

import lombok.*;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class UserAuth implements UserDetails {
  private String userId;
  private String phoneNumber;
  private String username;
  private boolean whatsAppEnabled;
  private String email;
  private String userType;
  private List<GrantedAuthority> authorities;

  public Collection<? extends GrantedAuthority> getAuthorities() {
    if (this.authorities != null) {
      return this.authorities;
    }
    // Default authorities if not set
    return this.authorities =
        Arrays.stream("USER".split(","))
            .map(SimpleGrantedAuthority::new)
            .collect(Collectors.toList());
  }

  @Override
  public String getPassword() {
    return this.phoneNumber;
  }

  @Override
  public String getUsername() {
    return this.phoneNumber;
  }

  @Override
  public boolean isAccountNonExpired() {
    return true;
  }

  @Override
  public boolean isAccountNonLocked() {
    return true;
  }

  @Override
  public boolean isCredentialsNonExpired() {
    return true;
  }

  @Override
  public boolean isEnabled() {
    return false;
  }
}
