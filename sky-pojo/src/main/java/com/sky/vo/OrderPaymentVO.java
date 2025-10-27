package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderPaymentVO implements Serializable {

    private String nonceStr; //ランダム文字列
    private String paySign; //署名
    private String timeStamp; //タイムスタンプ
    private String signType; //署名アルゴリズム
    private String packageStr; //統合注文インターフェースが返す prepay_id パラメータ値

}
