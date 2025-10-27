package com.sky.controller.admin;

import com.sky.dto.CategoryDTO;
import com.sky.dto.CategoryPageQueryDTO;
import com.sky.entity.Category;
import com.sky.result.PageResult;
import com.sky.result.Result;
import com.sky.service.CategoryService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

/**
 * カテゴリ管理
 */
@RestController
@RequestMapping("/admin/category")
@Api(tags = "カテゴリ関連インターフェース")
@Slf4j
public class CategoryController {

    @Autowired
    private CategoryService categoryService;

    /**
     * カテゴリ追加
     * @param categoryDTO
     * @return
     */
    @PostMapping
    @ApiOperation("カテゴリ追加")
    public Result<String> save(@RequestBody CategoryDTO categoryDTO){
        log.info("カテゴリ追加：{}", categoryDTO);
        categoryService.save(categoryDTO);
        return Result.success();
    }

    /**
     * カテゴリページングクエリ
     * @param categoryPageQueryDTO
     * @return
     */
    @GetMapping("/page")
    @ApiOperation("カテゴリページングクエリ")
    public Result<PageResult> page(CategoryPageQueryDTO categoryPageQueryDTO){
        log.info("ページングクエリ：{}", categoryPageQueryDTO);
        PageResult pageResult = categoryService.pageQuery(categoryPageQueryDTO);
        return Result.success(pageResult);
    }

    /**
     * カテゴリ削除
     * @param id
     * @return
     */
    @DeleteMapping
    @ApiOperation("カテゴリ削除")
    public Result<String> deleteById(Long id){
        log.info("カテゴリ削除：{}", id);
        categoryService.deleteById(id);
        return Result.success();
    }

    /**
     * カテゴリ編集
     * @param categoryDTO
     * @return
     */
    @PutMapping
    @ApiOperation("カテゴリ編集")
    public Result<String> update(@RequestBody CategoryDTO categoryDTO){
        log.info("カテゴリ編集：{}", categoryDTO);
        categoryService.update(categoryDTO);
        return Result.success();
    }

    /**
     * カテゴリ有効化、無効化
     * @param status
     * @param id
     * @return
     */
    @PostMapping("/status/{status}")
    @ApiOperation("カテゴリ有効化無効化")
    public Result<String> startOrStop(@PathVariable("status") Integer status, Long id){
        log.info("カテゴリ有効化無効化：{}", status, id);
        categoryService.startOrStop(status,id);
        return Result.success();
    }

    /**
     * タイプ別にカテゴリをクエリ
     * @param type
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("タイプ別にカテゴリをクエリ")
    public Result<List<Category>> list(Integer type){
        log.info("タイプ別にカテゴリをクエリ：{}", type);
        List<Category> list = categoryService.list(type);
        return Result.success(list);
    }
}
