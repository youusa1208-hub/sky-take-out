package com.sky.vo;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 注文概要データ
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrderOverViewVO implements Serializable {
    //注文受付待ち数
    private Integer waitingOrders;

    //配送待ち数
    private Integer deliveredOrders;

    //完了数
    private Integer completedOrders;

    //キャンセル済み数
    private Integer cancelledOrders;

    //全注文
    private Integer allOrders;
}
