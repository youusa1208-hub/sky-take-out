package com.sky.properties;

import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "sky.wechat")
@Data
public class WeChatProperties {

    private String appid; //ミニプログラムのappid
    private String secret; //ミニプログラムのシークレット
    private String mchid; //加盟店番号
    private String mchSerialNo; //加盟店API証明書の証明書シリアル番号
    private String privateKeyFilePath; //加盟店秘密鍵ファイル
    private String apiV3Key; //証明書の復号化用キー
    private String weChatPayCertFilePath; //プラットフォーム証明書
    private String notifyUrl; //支払い成功時のコールバックアドレス
    private String refundNotifyUrl; //返金成功時のコールバックアドレス

}
