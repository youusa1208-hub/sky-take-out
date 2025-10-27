package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * 住所録
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AddressBook implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    // ユーザーID
    private Long userId;

    //受取人
    private String consignee;

    //電話番号
    private String phone;

    //性別 0: 女性 1: 男性
    private String sex;

    //省級行政区コード
    private String provinceCode;

    //省級名称
    private String provinceName;

    //市級行政区コード
    private String cityCode;

    //市級名称
    private String cityName;

    //区級行政区コード
    private String districtCode;

    //区級名称
    private String districtName;

    //詳細住所
    private String detail;

    //タグ
    private String label;

    //デフォルトかどうか 0: いいえ 1: はい
    private Integer isDefault;
}
