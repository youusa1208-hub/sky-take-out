package com.sky.entity;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Category implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;

    //タイプ: 1 料理カテゴリ 2 セットメニューカテゴリ
    private Integer type;

    //カテゴリ名
    private String name;

    //順序
    private Integer sort;

    //カテゴリステータス 0: 無効 1: 有効
    private Integer status;

    //作成時間
    private LocalDateTime createTime;

    //更新時間
    private LocalDateTime updateTime;

    //作成者
    private Long createUser;

    //更新者
    private Long updateUser;
}
