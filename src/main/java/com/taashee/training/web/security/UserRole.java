package com.taashee.training.web.security;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import static com.taashee.training.web.security.UserPermission.READ;
import static com.taashee.training.web.security.UserPermission.WRITE;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;


public enum UserRole {
	ADMIN(new HashSet<>(Arrays.asList(READ, WRITE))),
	USER(new HashSet<>(Collections.singletonList(READ)));


   private final Set<UserPermission> permissions;

private UserRole(Set<UserPermission> permissions) {
	this.permissions = permissions;
}

public Set<UserPermission> getPermissions(){
	return permissions;
}

   public Set<SimpleGrantedAuthority> getGrantedAuthorities()
   {
	   Set<SimpleGrantedAuthority>  grantedAuthorities=getPermissions().stream().map(permission->new SimpleGrantedAuthority(permission.getPermission())).collect(Collectors.toSet());
      return grantedAuthorities;
   }

   
}
