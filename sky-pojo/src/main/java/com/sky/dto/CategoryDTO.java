package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class CategoryDTO implements Serializable {

    //主キー
    private Long id;

    //タイプ 1: 料理カテゴリ 2: セットメニューカテゴリ
    private Integer type;

    //カテゴリ名
    private String name;

    //ソート
    private Integer sort;

}
