package com.sky.service;

import com.sky.dto.SetmealDTO;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.result.PageResult;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;

import java.util.List;

public interface SetmealService {

    /**
     * セットメニュー追加、同時にセットメニューと料理の関連を保存
     *
     * @param setmealDTO
     */
    void saveWithDish(SetmealDTO setmealDTO);

    /**
     * ページング検索
     *
     * @param setmealPageQueryDTO
     * @return
     */
    PageResult pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);

    /**
     * セットメニュー一括削除
     *
     * @param ids
     */
    void deleteBatch(List<Long> ids);

    /**
     * idでセットメニューと関連する料理データを検索
     *
     * @param id
     * @return
     */
    SetmealVO getByIdWithDish(Long id);

    /**
     * セットメニュー編集
     *
     * @param setmealDTO
     */
    void update(SetmealDTO setmealDTO);

    /**
     * セットメニュー販売開始、停止
     *
     * @param status
     * @param id
     */
    void startOrStop(Integer status, Long id);

    /**
     * 条件検索
     * @param setmeal
     * @return
     */
    List<Setmeal> list(Setmeal setmeal);

    /**
     * idで料理オプションを検索
     * @param id
     * @return
     */
    List<DishItemVO> getDishItemById(Long id);
}
