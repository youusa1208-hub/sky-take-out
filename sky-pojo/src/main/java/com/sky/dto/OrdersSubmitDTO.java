package com.sky.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class OrdersSubmitDTO implements Serializable {
    //住所録ID
    private Long addressBookId;
    //支払い方法
    private int payMethod;
    //備考
    private String remark;
    //お届け予定時間
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd HH:mm:ss")
    private LocalDateTime estimatedDeliveryTime;
    //配送状態 1: すぐに配達 0: 具体な時間選択
    private Integer deliveryStatus;
    //食器の数
    private Integer tablewareNumber;
    //食器の数の状態 1: 食事量に応じて提供 0: 具体的な数を選択
    private Integer tablewareStatus;
    //パッケージ料金
    private Integer packAmount;
    //合計金額
    private BigDecimal amount;
}
