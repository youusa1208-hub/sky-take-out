package com.sky.controller.admin;

import com.sky.result.Result;
import com.sky.service.WorkspaceService;
import com.sky.vo.BusinessDataVO;
import com.sky.vo.DishOverViewVO;
import com.sky.vo.OrderOverViewVO;
import com.sky.vo.SetmealOverViewVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;
import java.time.LocalTime;

/**
 * ワークスペース
 */
@RestController
@RequestMapping("/admin/workspace")
@Slf4j
@Api(tags = "ワークスペース関連インターフェース")
public class WorkSpaceController {

    @Autowired
    private WorkspaceService workspaceService;

    /**
     * ワークスペース当日データを検索
     * @return
     */
    @GetMapping("/businessData")
    @ApiOperation("ワークスペース当日データを検索")
    public Result<BusinessDataVO> businessData(){
        //当日の開始時間を取得
        LocalDateTime begin = LocalDateTime.now().with(LocalTime.MIN);
        //当日の終了時間を取得
        LocalDateTime end = LocalDateTime.now().with(LocalTime.MAX);

        BusinessDataVO businessDataVO = workspaceService.getBusinessData(begin, end);
        return Result.success(businessDataVO);
    }

    /**
     * 注文管理データをクエリ
     * @return
     */
    @GetMapping("/overviewOrders")
    @ApiOperation("注文管理データをクエリ")
    public Result<OrderOverViewVO> orderOverView(){
        return Result.success(workspaceService.getOrderOverView());
    }

    /**
     * 料理概要をクエリ
     * @return
     */
    @GetMapping("/overviewDishes")
    @ApiOperation("料理概要をクエリ")
    public Result<DishOverViewVO> dishOverView(){
        return Result.success(workspaceService.getDishOverView());
    }

    /**
     * セットメニュー概要を検索
     * @return
     */
    @GetMapping("/overviewSetmeals")
    @ApiOperation("セットメニュー概要を検索")
    public Result<SetmealOverViewVO> setmealOverView(){
        return Result.success(workspaceService.getSetmealOverView());
    }
}
