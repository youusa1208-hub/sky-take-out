package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class OrdersConfirmDTO implements Serializable {

    private Long id;
    //注文ステータス 1: 支払い待ち 2: 注文受付待ち 3: 注文受付済み 4: 配送中 5: 完了 6: キャンセル済み 7: 返金
    private Integer status;

}
