package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;

/**
 * 注文明細
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetail implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    //名称
    private String name;

    //注文ID
    private Long orderId;

    //料理ID
    private Long dishId;

    //セットメニューID
    private Long setmealId;

    //味
    private String dishFlavor;

    //数量
    private Integer number;

    //金額
    private BigDecimal amount;

    //画像
    private String image;
}
