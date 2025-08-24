package com.agrosense.gateway_service.Util;

import java.util.Date;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;


@Component
public class JwtUtil {


private String SECRET_KEY = "asd@JL@JL#KJHKHKsdfH#K$@H#L$@L#J$L@J#L$J@L#J$"; // use env variable in production


public boolean validateToken(String token) {
try {
Claims claims = Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
return !claims.getExpiration().before(new Date());
} catch (Exception e) {
return false;
}
}


public String extractUsername(String token) {
Claims claims = Jwts.parser().setSigningKey(SECRET_KEY).parseClaimsJws(token).getBody();
return claims.getSubject();
}
}