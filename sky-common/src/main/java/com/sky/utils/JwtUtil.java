package com.sky.utils;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.Map;

public class JwtUtil {
    /**
     * JWT生成
     * Hs256アルゴリズムを使用、秘密鍵は固定キーを使用
     *
     * @param secretKey  jwt秘密鍵
     * @param ttlMillis  jwt有効期限(ミリ秒)
     * @param claims    設定情報
     * @return
     */
    public static String createJWT(String secretKey, long ttlMillis, Map<String, Object> claims) {
        // 署名時に使用する署名アルゴリズムを指定、つまりheader部分
        SignatureAlgorithm signatureAlgorithm = SignatureAlgorithm.HS256;

        // JWT生成時間
        long expMillis = System.currentTimeMillis() + ttlMillis;
        Date exp = new Date(expMillis);

        // jwtのbodyを設定
        JwtBuilder builder = Jwts.builder()
                // プライベート宣言がある場合、必ず最初にこの独自のプライベート宣言を設定する必要があります。これはbuilderのclaimに値を設定するものであり、一度標準宣言の値設定後に記述すると、標準宣言を上書きしてしまいます。
                .setClaims(claims)
                // 署名に使用する署名アルゴリズムと秘密鍵を設定
                .signWith(signatureAlgorithm, secretKey.getBytes(StandardCharsets.UTF_8))
                // 有効期限を設定
                .setExpiration(exp);

        return builder.compact();
    }

    /**
     * トークン復号化
     *
     * @param secretKey jwt秘密鍵 この秘密鍵はサーバー側で確実に保管してください。外部に漏洩すると署名が偽造される可能性があります。複数のクライアントとの連携を想定する場合は複数に改造することを推奨します。
     * @param token     暗号化されたトークン
     * @return
     */
    public static Claims parseJWT(String secretKey, String token) {
        // DefaultJwtParserを取得
        Claims claims = Jwts.parser()
                // 署名用の秘密鍵を設定
                .setSigningKey(secretKey.getBytes(StandardCharsets.UTF_8))
                // 解析が必要なjwtを設定
                .parseClaimsJws(token).getBody();
        return claims;
    }

}
