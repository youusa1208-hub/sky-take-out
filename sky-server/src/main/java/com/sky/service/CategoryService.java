package com.sky.service;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;
import java.util.List;

public interface CategoryService {

    /**
     * カテゴリ追加
     * @param categoryDTO
     */
    void save(CategoryDTO categoryDTO);

    /**
     * ページング検索
     * @param categoryPageQueryDTO
     * @return
     */
    PageResult pageQuery(CategoryPageQueryDTO categoryPageQueryDTO);

    /**
     * idでカテゴリ削除
     * @param id
     */
    void deleteById(Long id);

    /**
     * カテゴリ編集
     * @param categoryDTO
     */
    void update(CategoryDTO categoryDTO);

    /**
     * カテゴリ有効化、無効化
     * @param status
     * @param id
     */
    void startOrStop(Integer status, Long id);

    /**
     * タイプでカテゴリ検索
     * @param type
     * @return
     */
    List<Category> list(Integer type);
}
