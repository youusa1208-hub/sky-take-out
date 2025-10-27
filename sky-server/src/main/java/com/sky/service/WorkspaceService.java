package com.sky.service;

import com.sky.vo.BusinessDataVO;
import com.sky.vo.DishOverViewVO;
import com.sky.vo.OrderOverViewVO;
import com.sky.vo.SetmealOverViewVO;
import java.time.LocalDateTime;

public interface WorkspaceService {

    /**
     * 時間帯別で営業データを統計
     * @param begin
     * @param end
     * @return
     */
    BusinessDataVO getBusinessData(LocalDateTime begin, LocalDateTime end);

    /**
     * 注文管理データを検索
     * @return
     */
    OrderOverViewVO getOrderOverView();

    /**
     * 料理概要を検索
     * @return
     */
    DishOverViewVO getDishOverView();

    /**
     * セットメニュー概要を検索
     * @return
     */
    SetmealOverViewVO getSetmealOverView();

}
