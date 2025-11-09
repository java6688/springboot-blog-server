package com.microopenai.blog;

import io.jsonwebtoken.*;

import java.util.Date;
import java.util.UUID;

import static org.apache.tomcat.util.codec.binary.Base64.encodeBase64;
import static sun.plugin2.util.SystemUtil.decodeBase64;

public class Test {

    private long time = 1000*60*60*24;  // 到期时间1天
    private String signature = "admin"; // 签名，使用加密/解密
    @org.junit.jupiter.api.Test
    public void jwt() {
        JwtBuilder builder = Jwts.builder();
        String jwtToken = builder
                // 1.header设置 { "typ": "JWT", "alg": "JS256" }
                .setHeaderParam("typ", "JWT")
                .setHeaderParam("alg", "HS256")
                // 2.payload设置
                .claim("username", "liu")
                .claim("role", "admin")
                .setSubject("admin-test")     // 签名，参数可自定义
                .setExpiration(new Date(System.currentTimeMillis()+time))     // 当前系统时间+到期时长
                .setId(UUID.randomUUID().toString())
                // 3.设置签名signature
                .signWith(SignatureAlgorithm.HS256, signature)
                .compact();
        System.out.println(jwtToken);
    }

    @org.junit.jupiter.api.Test
    public void parse() {
        String token = "eyJ0eXAiOiJKV1QiLCJhbGciOiJIUzI1NiJ9.eyJ1c2VybmFtZSI6ImxpdSIsInJvbGUiOiJhZG1pbiIsInN1YiI6ImFkbWluLXRlc3QiLCJleHAiOjE2ODkwNjI3OTUsImp0aSI6IjkwZjAyZDVjLWVhMWItNGFkYy05NGVmLTlhZGVlMDM1OGZhNiJ9.3cnoEAyvRowXm2P8rymUP3y1BE36a7MzpSKo-XHHwvY";
        JwtParser parser = Jwts.parser();
        Jws<Claims> claimsJws = parser.setSigningKey(signature).parseClaimsJws(token);
        Claims claims = claimsJws.getBody();
        System.out.println(claims.getSubject());
        System.out.println(claims.getId());
        System.out.println(claims.get("username"));
        System.out.println(claims.get("role"));
        System.out.println(claims.getExpiration());
    }
}
