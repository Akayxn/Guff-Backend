package com.akayxn.guff.service;

import com.akayxn.guff.model.User;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {

    @Value("${jwt.secret.key}")
    private String rawSecretKey;

   public String generateToken(User user){
       return Jwts.builder()
               .subject(user.getEmail())
               .issuedAt(new Date())
               .expiration(new Date(System.currentTimeMillis() + 1000 * 60 *60 *24))
               .signWith(getSigningKey())
               .compact();
   }

  public String getEmailFromToken(String token){
       return getPayload(token).getSubject();
  }

  public boolean isValidToken(User user,String token){

       var payload = getPayload(token);

       return user.getEmail().equals(payload.getSubject())
       && new Date().before(payload.getExpiration());

//        the new date().before is basically checking todays date with the expiration Date
//      my dumbass keeps on forgetting  but its simple its comparing to days date with the expiration
//      and if today's date is before the expiration we get true else false
    }

    private Claims getPayload(String token){
       return Jwts.parser()
               .verifyWith(getSigningKey())
               .build()
               .parseSignedClaims(token)
               .getPayload();
    }

    private SecretKey getSigningKey(){

        byte[] keyBytes = Decoders.BASE64.decode(rawSecretKey);

        return Keys.hmacShaKeyFor(keyBytes);
    }

}
