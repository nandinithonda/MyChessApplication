package com.taashee.training.web.security;

public enum UserPermission {
  READ("read"),WRITE("write");

	private final String permissions;

	private UserPermission(String permissions) {
		this.permissions = permissions;
	}

	public String getPermission() {
		return permissions;
	}
	
	
}
