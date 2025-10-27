package com.sky.dto;

import com.sky.entity.SetmealDish;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
public class SetmealDTO implements Serializable {

    private Long id;

    //カテゴリID
    private Long categoryId;

    //セットメニュー名
    private String name;

    //セットメニュープライス
    private BigDecimal price;

    //ステータス 0: 停用 1: 有効
    private Integer status;

    //詳細情報
    private String description;

    //画像
    private String image;

    //セットメニューコース料理関係
    private List<SetmealDish> setmealDishes = new ArrayList<>();

}
