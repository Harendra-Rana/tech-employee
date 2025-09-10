package com.employee1.employee1.security;

import java.util.Date;

import org.springframework.stereotype.Service;

import lombok.Data;



@Data
public class JwtTokenClaims {
	
	private String username;
    private Date expiration;

	
	
}
