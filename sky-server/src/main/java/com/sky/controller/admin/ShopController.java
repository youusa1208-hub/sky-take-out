package com.sky.controller.admin;

import com.sky.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.web.bind.annotation.*;

@RestController("adminShopController")
@RequestMapping("/admin/shop")
@Slf4j
@Api(tags = "店舗関連インターフェース")
public class ShopController {

    private static final String KEY = "SHOP_STATUS";

    @Autowired
    private RedisTemplate redisTemplate;
    /**
     * 営業ステータス設定
     */
    @PutMapping("/{status}")
    @ApiOperation("営業ステータス設定")
    public Result setStatus(@PathVariable Integer status) {
        log.info("店舗営業ステータス設定: {}", status == 1 ? "営業中" : "休業中");
        redisTemplate.opsForValue().set(KEY, status);
        return Result.success();
    }

    /**
     * 営業ステータス取得
     */
    @GetMapping("/status")
    @ApiOperation("営業ステータス取得")
    public Result<Integer> getStatus() {
        Integer status = (Integer) redisTemplate.opsForValue().get(KEY);
        log.info("店舗営業ステータス取得: {}", status == 1 ? "営業中" : "休業中");
        return Result.success(status);
    }
}
