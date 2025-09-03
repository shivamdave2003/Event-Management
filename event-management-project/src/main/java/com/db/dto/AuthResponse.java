package com.db.dto;

public class AuthResponse {


	private String Token;

	public String getToken() {
		return Token;
	}

	public void setToken(String token) {
		Token = token;
	}
	public AuthResponse(String token)
	{
		this.Token=token;
	}
}
