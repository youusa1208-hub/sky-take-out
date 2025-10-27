package com.sky.dto;

import lombok.Data;

import java.io.Serializable;

@Data
public class CategoryPageQueryDTO implements Serializable {

    //ページ番号
    private int page;

    //1ページあたりのレコード数
    private int pageSize;

    //カテゴリ名
    private String name;

    //カテゴリタイプ 1: 料理カテゴリ 2: セットメニューカテゴリ
    private Integer type;

}
