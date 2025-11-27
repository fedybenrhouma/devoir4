package com.example.myentreprise.sercurity;

import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.interfaces.DecodedJWT;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
public class JWTAuthorizationFilter extends OncePerRequestFilter {
  @Override
  protected void doFilterInternal(HttpServletRequest request,
                                  HttpServletResponse response,
                                  FilterChain filterChain)
    throws ServletException, IOException {
    String jwt =request.getHeader("Authorization");
    System.out.println("🔍 JWT Filter - Authorization Header: " + jwt);
    
    if (jwt==null || !jwt.startsWith(SecParams.PREFIX))
    {
      System.out.println("⚠️ JWT Filter - No valid JWT token found");
      filterChain.doFilter(request, response);
      return;
    }
    
    try {
      JWTVerifier verifier =
        JWT.require(Algorithm.HMAC256(SecParams.SECRET)).build();
      //enlever le préfixe Bearer du jwt
      jwt= jwt.substring(SecParams.PREFIX.length());
      DecodedJWT decodedJWT = verifier.verify(jwt);
      String username = decodedJWT.getSubject();
      List<String> roles =
        decodedJWT.getClaims().get("roles").asList(String.class);
      
      System.out.println("✅ JWT Filter - User: " + username);
      System.out.println("✅ JWT Filter - Roles: " + roles);
      
      Collection <GrantedAuthority> authorities = new
        ArrayList<GrantedAuthority>();
      for (String r : roles)
        authorities.add(new SimpleGrantedAuthority(r));
      UsernamePasswordAuthenticationToken user =
        new
          UsernamePasswordAuthenticationToken(username,null,authorities);
      SecurityContextHolder.getContext().setAuthentication(user);
      
      System.out.println("✅ JWT Filter - Authentication set successfully");
    } catch (Exception e) {
      System.out.println("❌ JWT Filter - Error: " + e.getMessage());
      e.printStackTrace();
    }
    
    filterChain.doFilter(request, response);
  }
}
