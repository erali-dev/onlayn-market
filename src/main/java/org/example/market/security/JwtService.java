package org.example.market.security;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;
import javax.crypto.SecretKey;
import java.math.BigDecimal;
import java.util.Date;

@Service
public class JwtService {

    private SecretKey signKey(){
        // Kalit uzunligi kamida 32-64 belgi bo'lishi shart
        byte[] keyBytes = Decoders.BASE64.decode("qwertyuijhgfdsdbnmwertyuiojghfdhjuguygdcjbcwahcsakuvgfjauy");
        return Keys.hmacShaKeyFor(keyBytes);
    }

    // Yangilangan metod: phone, id va balance qabul qiladi
    public String generateToken(String phone, Long userId, BigDecimal balance,String role) {
        return Jwts.builder()
                .subject(phone)
                .claim("id", userId)      // Frontend uchun ID
                .claim("balance", balance)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60 * 10))
                .signWith(signKey())
                .compact();
    }

    public boolean isValidToken(String token){
        try{
            Jwts.parser().verifyWith(signKey()).build().parseSignedClaims(token);
            return true;
        } catch (Exception e){
            return false;
        }
    }

    public String getUserPhone(String token){
        return Jwts.parser()
                .verifyWith(signKey())
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }
}