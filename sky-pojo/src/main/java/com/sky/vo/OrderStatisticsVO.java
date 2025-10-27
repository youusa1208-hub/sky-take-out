package com.sky.vo;

import lombok.Data;
import java.io.Serializable;

@Data
public class OrderStatisticsVO implements Serializable {
    //注文受付待ち数
    private Integer toBeConfirmed;

    //配送待ち数
    private Integer confirmed;

    //配送中数
    private Integer deliveryInProgress;
}
