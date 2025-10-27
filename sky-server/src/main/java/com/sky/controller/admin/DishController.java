package com.sky.controller.admin;

import com.sky.dto.DishDTO;
import com.sky.dto.DishPageQueryDTO;
import com.sky.entity.Dish;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.DishService;
import com.sky.vo.DishVO;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Set;

/**
 * 料理管理
 */
@RestController
@RequestMapping("/admin/dish")
@Api(tags = "料理関連インターフェース")
@Slf4j
public class DishController {

    @Autowired
    private DishService dishService;
    @Autowired
    private RedisTemplate redisTemplate;

    /**
     * 料理追加
     *
     * @param dishDTO
     * @return
     */
    @PostMapping
    @ApiOperation("料理追加")
    public Result save(@RequestBody DishDTO dishDTO) {
        log.info("料理追加：{}", dishDTO);
        dishService.saveWithFlavor(dishDTO);

        //キャッシュデータをクリア
        String key = "dish_" + dishDTO.getCategoryId();
        cleanCache(key);
        return Result.success();
    }

    /**
     * 料理ページング検索
     *
     * @param dishPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation("料理ページング検索")
    public Result<PageResult> page(DishPageQueryDTO dishPageQueryDTO) {
        log.info("料理ページング検索:{}", dishPageQueryDTO);
        PageResult pageResult = dishService.pageQuery(dishPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * 料理一括削除
     *
     * @param ids
     * @return
     */
    @DeleteMapping
    @ApiOperation("料理一括削除")
    public Result delete(@RequestParam List<Long> ids) {
        log.info("料理一括削除：{}", ids);
        dishService.deleteBatch(ids);

        //すべての料理キャッシュデータをクリア、dish_で始まるすべてのkey
        cleanCache("dish_*");

        return Result.success();
    }

    /**
     * idで料理を検索
     *
     * @param id
     * @return
     */
    @GetMapping("/{id}")
    @ApiOperation("idで料理を検索")
    public Result<DishVO> getById(@PathVariable Long id) {
        log.info("idで料理を検索：{}", id);
        DishVO dishVO = dishService.getByIdWithFlavor(id);
        return Result.success(dishVO);
    }

    /**
     * 料理編集
     *
     * @param dishDTO
     * @return
     */
    @PutMapping
    @ApiOperation("料理編集")
    public Result update(@RequestBody DishDTO dishDTO) {
        log.info("料理編集：{}", dishDTO);
        dishService.updateWithFlavor(dishDTO);

        //すべての料理キャッシュデータをクリア、dish_で始まるすべてのkey
        cleanCache("dish_*");

        return Result.success();
    }

    /**
     * 料理販売開始・停止
     *
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    @ApiOperation("料理販売開始・停止")
    public Result<String> startOrStop(@PathVariable Integer status, Long id) {
        dishService.startOrStop(status, id);

        //すべての料理キャッシュデータをクリア、dish_で始まるすべてのkey
        cleanCache("dish_*");

        return Result.success();
    }

    /**
     * カテゴリidで料理を検索
     *
     * @param categoryId
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("カテゴリidで料理を検索")
    public Result<List<Dish>> list(Long categoryId) {
        List<Dish> list = dishService.list(categoryId);
        return Result.success(list);
    }

    /**
     * キャッシュデータをクリア
     * @param pattern
     */
    private void cleanCache(String pattern){
        Set keys = redisTemplate.keys(pattern);
        redisTemplate.delete(keys);
    }
}
