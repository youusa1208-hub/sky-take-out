package com.sky.properties;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "sky.jwt")
@Data
public class JwtProperties {

    /**
     * 管理端従業員用JWTトークン生成関連設定
     */
    private String adminSecretKey;
    private long adminTtl;
    private String adminTokenName;

    /**
     * ユーザー端WeChat用JWTトークン生成関連設定
     */
    private String userSecretKey;
    private long userTtl;
    private String userTokenName;

}
