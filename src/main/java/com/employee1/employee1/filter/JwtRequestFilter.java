package com.employee1.employee1.filter;

import java.io.IOException;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.AuthorityUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.employee1.employee1.config.SecurityContext;
import com.employee1.employee1.security.CustomUserDetailsService;
import com.employee1.employee1.security.JWTService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class JwtRequestFilter extends OncePerRequestFilter{
	
	@Autowired
	private JWTService jwtService;

	private final CustomUserDetailsService detailsService;       // final → must be provided

    public JwtRequestFilter(CustomUserDetailsService detailsService) {
        this.detailsService = detailsService;
    }

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
			throws ServletException, IOException {
		
		  String header = request.getHeader(SecurityContext.HEADER);

	        if (header != null && header.startsWith("Bearer ")) {
	            try {
	                String token = header.substring(7);

	                SecretKey key = Keys.hmacShaKeyFor(SecurityContext.JWT_KEY.getBytes());

	                Claims claims = Jwts.parserBuilder()
	                        .setSigningKey(key)
	                        .build()
	                        .parseClaimsJws(token)
	                        .getBody();

	                String username = claims.get("username", String.class);
	                String authority = claims.get("authorities", String.class);

	                List<GrantedAuthority> auths = AuthorityUtils.commaSeparatedStringToAuthorityList(
	                        authority == null ? "" : authority);

	                UserDetails user = detailsService.loadUserByUsername(username);

	                Authentication auth = new UsernamePasswordAuthenticationToken(user, null, auths);
	                SecurityContextHolder.getContext().setAuthentication(auth);

	            } catch (Exception e) {
	                throw new BadCredentialsException("Invalid token...", e);
	            }
	        }

	        filterChain.doFilter(request, response);
	    }
	protected boolean shouldNotFilter(HttpServletRequest request) throws ServletException{
		
		return request.getServletPath().equals("/login");
		
	}

	
	
	

//	----------------------------------------------------------------------------------------------------------------
	
//	@Autowired
//	ApplicationContext context;

//	@Override
//	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
//			throws ServletException, IOException {
//
//		String token=null;
//		String username=null;
//		
////		Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJqb255LmRvZUBleGFtcGxlLmNvbSIsImlhdCI6MTc1NDczOTg4MiwiZXhwIjoxNzU0NzM5OTkwfQ.MhQcmTbIqJuV-QbFUrqH0Q3SRz8F7uwn6d8b06bQYrw
//		
//		// 1. Get the Authorization header from the request
//        String authHeader = request.getHeader("Authorization");
//
//        // 2. Validate the header (check for null AND correct prefix)
//        if (authHeader != null && authHeader.startsWith("Bearer ")) {
//           token = authHeader.substring(7);
//           
//           // Extract username from token
//           username = jwtService.extractUserName(token);
//           System.out.println("-------------------->"+username);
//           
//        }
//        
//        // 3. Authenticate if username is present and no authentication exists yet
//        if (username != null && SecurityContextHolder.getContext().getAuthentication() == null) {
//        	
//        	 // Load user details from DB
//        	UserDetails usrDetail = context.getBean(CustomUserDetailsService.class).loadUserByUsername(username);
//        	System.out.println("----------------userD---->"+usrDetail);
//        	
//        	// Validate token
//        	boolean isValid = jwtService.validateToken(token, usrDetail);
//            System.out.println("Token valid? " + isValid);
//			if (isValid) {
//				UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(usrDetail, null, usrDetail.getAuthorities());
//				 System.out.println("Created authToken: " + authToken);
//				authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
//				System.out.println("------------auTok-------->"+authToken);
//				
//				
//				 // Store authentication in context
//				SecurityContextHolder.getContext().setAuthentication(authToken);
//			}
//		}
//        filterChain.doFilter(request, response);
//		
//	}

}
