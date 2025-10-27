package com.sky.mapper;

import com.sky.entity.DishFlavor;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper
public interface DishFlavorMapper {

    /**
     * バルク挿入味データ
     * @param flavors
     */
    void insertBatch(List<DishFlavor> flavors);


    /**
     * 料理idで対応する味データを削除
     */
    @Delete("delete from dish_flavor where dish_id = #{dishId}")
    void deleteByDishId(Long dihsId);

    /**
     * 料理idsで対応する味データをバルク削除
     */
    void deleteByDishIds(List<Long> dishIds);

    /**
     * 料理idで対応する味データを検索
     */
    @Select("select * from dish_flavor where dish_id = #{dishId}")
    List<DishFlavor> getByDishId(Long dishId);
}
