package com.sky.mapper;

import com.github.pagehelper.Page;
import com.sky.dto.SetmealPageQueryDTO;
import com.sky.entity.Setmeal;
import com.sky.vo.DishItemVO;
import com.sky.vo.SetmealVO;
import org.apache.ibatis.annotations.Delete;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;
import java.util.Map;

@Mapper
public interface SetmealMapper {

    /**
     * カテゴリidでセットメニューアイテム数を検索
     *
     * @param id
     * @return
     */
    @Select("select count(id) from setmeal where category_id = #{categoryId}")
    Integer countByCategoryId(Long id);

    /**
     * idでセットメニューを編集
     *
     * @param setmeal
     */
    void update(Setmeal setmeal);

    /**
     * セットメニュー追加
     *
     * @param setmeal
     */
    void insert(Setmeal setmeal);

    /**
     * ページング検索
     * @param setmealPageQueryDTO
     * @return
     */
    Page<SetmealVO> pageQuery(SetmealPageQueryDTO setmealPageQueryDTO);

    /**
     * idでセットメニューを検索
     * @param id
     * @return
     */
    @Select("select * from setmeal where id = #{id}")
    Setmeal getById(Long id);

    /**
     * idでセットメニューを削除
     * @param setmealId
     */
    @Delete("delete from setmeal where id = #{id}")
    void deleteById(Long setmealId);

    /**
     * idでセットメニューとセットメニューアイテムの関係を検索
     * @param id
     * @return
     */
    SetmealVO getByIdWithDish(Long id);

    /**
     * 動的条件でセットメニューを検索
     * @param setmeal
     * @return
     */
    List<Setmeal> list(Setmeal setmeal);

    /**
     * セットメニューidで料理オプションを検索
     * @param setmealId
     * @return
     */
    @Select("select sd.name, sd.copies, d.image, d.description " +
            "from setmeal_dish sd left join dish d on sd.dish_id = d.id " +
            "where sd.setmeal_id = #{setmealId}")
    List<DishItemVO> getDishItemBySetmealId(Long setmealId);

    /**
     * 条件でセットメニューアイテム数を統計
     * @param map
     * @return
     */
    Integer countByMap(Map map);
}
