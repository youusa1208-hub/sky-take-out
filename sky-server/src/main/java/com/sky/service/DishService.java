package com.sky.service;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.vo.DishVO;

import java.util.List;

public interface DishService {

    /**
     * 料理と対応する味を追加
     *
     * @param dishDTO
     */
    public void saveWithFlavor(DishDTO dishDTO);

    /**
     * 料理ページング検索
     *
     * @param dishPageQueryDTO
     * @return
     */
    PageResult pageQuery(DishPageQueryDTO dishPageQueryDTO);

    /**
     * 料理一括削除
     *
     * @param ids
     */
    void deleteBatch(List<Long> ids);

    /**
     * idで料理と対応する味データを検索
     *
     * @param id
     * @return
     */
    DishVO getByIdWithFlavor(Long id);

    /**
     * idで料理基本情報と対応する味情報を編集
     *
     * @param dishDTO
     */
    void updateWithFlavor(DishDTO dishDTO);

    /**
     * 料理販売開始・停止
     *
     * @param status
     * @param id
     */
    void startOrStop(Integer status, Long id);

    /**
     * カテゴリidで料理を検索
     *
     * @param categoryId
     * @return
     */
    List<Dish> list(Long categoryId);

    /**
     * 条件で料理と味を検索
     * @param dish
     * @return
     */
    List<DishVO> listWithFlavor(Dish dish);
}
