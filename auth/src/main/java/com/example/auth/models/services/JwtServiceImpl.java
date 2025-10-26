package com.example.auth.models.services;

import ch.qos.logback.core.joran.conditional.IfAction;
import com.example.auth.models.dao.IRoleDao;
import com.example.auth.models.entity.Users;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.security.NoSuchAlgorithmException;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class JwtServiceImpl implements IJwtService{

    private static final String SECRET_KEY = "586E3272357538782F413F4428472B4B6250655368566B597033733676397924";
    private final IRoleDao roleDao;

    // Genera una clave secreta para AES (reemplaza esto con tu propia lógica)
    // SecretKey aesKey = generateAESKey();

    // Cifra el payload con AES
  //  String encryptedPayload = encryptPayload(extraClaims, aesKey);

    @Override
    public String getToken(UserDetails user) {


        Map<String, Object> extraClaims = new HashMap<>();
        extraClaims.put("authorities", roleDao.findRolesByUser(user.getUsername()));
        extraClaims.put("usuario_id", ((Users) user).getIdUser());
        return generateGetToken(extraClaims, user);
    }

    @Override
    public String generateGetToken(Map<String, Object> extraClaims, UserDetails user) {

        return Jwts
                .builder()
                .setClaims(extraClaims)
                .setSubject(user.getUsername())
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis()+1000*60*24))
                .signWith(getKey(), SignatureAlgorithm.HS256)
                .compact();
    }

    @Override
    public Key getKey() {
        byte[] keyBytes= Decoders.BASE64.decode(SECRET_KEY);
        return Keys.hmacShaKeyFor(keyBytes);
    }

    @Override
    public String getUsernameFromToken(String token) {
        return getClaims(token, Claims::getSubject);
    }

    //nuevo
    @Override
    public boolean isTokenValid(String token, UserDetails userDetails) {
        final String username=getUsernameFromToken(token);
        return (username.equals(userDetails.getUsername()) && !isTokenExpired(token));
    }

    private Claims getAllClaims(String token){
        return Jwts
                .parserBuilder()
                .setSigningKey(getKey())
                .build()
                .parseClaimsJws(token)
                .getBody();
    }

    public <T> T getClaims(String token, Function<Claims, T> claimsResolver){
        final Claims claims=getAllClaims(token);
        return claimsResolver.apply(claims);
    }

    //validacion expiraciond etokens
    public Date getExpiration(String token){
        return getClaims(token, Claims::getExpiration);
    }
    private boolean isTokenExpired(String token){
        return getExpiration(token).before(new Date());
    }

   /* public static SecretKey generateAESKey() {
        try {
            // Inicializa el generador de claves para AES con un tamaño de clave de 256 bits
            KeyGenerator keyGen = KeyGenerator.getInstance("AES");
            keyGen.init(256); // Tamaño de clave en bits

            // Genera la clave secreta
            SecretKey secretKey = keyGen.generateKey();

            // Retorna la clave generada
            return secretKey;
        } catch (NoSuchAlgorithmException e) {
            // Maneja la excepción si el algoritmo no está disponible
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }

    public static String encryptPayload(Map<String, Object> payload, SecretKey aesKey) {
        try {
            // Convierte el payload a una cadena JSON (puedes usar una biblioteca como Gson)
           // String payloadJson = convertPayloadToJson(payload);

            // Inicializa el cifrador AES
            Cipher cipher = Cipher.getInstance("AES");
            cipher.init(Cipher.ENCRYPT_MODE, aesKey);

            // Cifra los datos del payload
            byte[] encryptedBytes = cipher.doFinal(payloadJson.getBytes(StandardCharsets.UTF_8));

            // Codifica los bytes cifrados en Base64 para obtener una cadena legible
            return Base64.getEncoder().encodeToString(encryptedBytes);
        } catch (Exception e) {
            // Maneja las excepciones adecuadamente
            e.printStackTrace();
            return null;
        }
    }
/*
    public static String convertPayloadToJson(Map<String, Object> payload) {
        try {
            // Crea una instancia de Gson
            Gson gson = new Gson();

            // Convierte el mapa de objetos a una cadena JSON
            return gson.toJson(payload);
        } catch (Exception e) {
            // Maneja las excepciones adecuadamente
            e.printStackTrace();
            return null;
        }
    }
*/
}
