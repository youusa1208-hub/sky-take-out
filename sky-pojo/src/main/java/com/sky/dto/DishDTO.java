package com.sky.dto;

import com.sky.entity.DishFlavor;
import lombok.Data;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Data
public class DishDTO implements Serializable {

    private Long id;
    //料理名
    private String name;
    //料理カテゴリID
    private Long categoryId;
    //料理価格
    private BigDecimal price;
    //画像
    private String image;
    //説明情報
    private String description;
    //0: 売り止め 1: 販売開始
    private Integer status;
    //味
    private List<DishFlavor> flavors = new ArrayList<>();

}
