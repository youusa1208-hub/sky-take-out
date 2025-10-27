package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 注文
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Orders implements Serializable {

    /**
     * 注文ステータス 1: 支払い待ち 2: 注文受付待ち 3: 注文受付済み 4: 配送中 5: 完了 6: キャンセル済み
     */
    public static final Integer PENDING_PAYMENT = 1;
    public static final Integer TO_BE_CONFIRMED = 2;
    public static final Integer CONFIRMED = 3;
    public static final Integer DELIVERY_IN_PROGRESS = 4;
    public static final Integer COMPLETED = 5;
    public static final Integer CANCELLED = 6;

    /**
     * 支払いステータス 0: 未払い 1: 支払い済み 2: 返金
     */
    public static final Integer UN_PAID = 0;
    public static final Integer PAID = 1;
    public static final Integer REFUND = 2;

    private static final long serialVersionUID = 1L;

    private Long id;

    //注文番号
    private String number;

    //注文ステータス 1: 支払い待ち 2: 注文受付待ち 3: 注文受付済み 4: 配送中 5: 完了 6: キャンセル済み 7: 返金
    private Integer status;

    //注文ユーザーID
    private Long userId;

    //住所ID
    private Long addressBookId;

    //注文時間
    private LocalDateTime orderTime;

    //支払い時間
    private LocalDateTime checkoutTime;

    //支払い方法 1: WeChat、2: Alipay
    private Integer payMethod;

    //支払いステータス 0: 未払い 1: 支払い済み 2: 返金
    private Integer payStatus;

    //実収金額
    private BigDecimal amount;

    //備考
    private String remark;

    //ユーザー名
    private String userName;

    //電話番号
    private String phone;

    //住所
    private String address;

    //受取人
    private String consignee;

    //注文キャンセル理由
    private String cancelReason;

    //注文拒否理由
    private String rejectionReason;

    //注文キャンセル時間
    private LocalDateTime cancelTime;

    //お届け予定時間
    private LocalDateTime estimatedDeliveryTime;

    //配送状態 1: すぐに配達 0: 具体な時間選択
    private Integer deliveryStatus;

    //お届け時間
    private LocalDateTime deliveryTime;

    //パッケージ料金
    private int packAmount;

    //食器の数
    private int tablewareNumber;

    //食器の数の状態 1: 食事量に応じて提供 0: 具体的な数を選択
    private Integer tablewareStatus;
}
