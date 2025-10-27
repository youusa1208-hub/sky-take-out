package com.sky.dto;

import com.sky.entity.OrderDetail;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrdersDTO implements Serializable {

    private Long id;

    //注文番号
    private String number;

    //注文ステータス 1: 支払い待ち、2: 配送待ち、3: 配送済み、4: 完了、5: キャンセル済み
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

    private List<OrderDetail> orderDetails;

}
