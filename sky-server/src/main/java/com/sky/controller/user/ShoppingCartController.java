package com.sky.controller.user;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;
import com.sky.result.Result;
import com.sky.service.ShoppingCartService;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user/shoppingCart")
@Slf4j
@Api(tags = "ショッピングカート関連インターフェース")
public class ShoppingCartController {

    @Autowired
    private ShoppingCartService shoppingCartService;

    /**
     * ショッピングカート追加
     * @param shoppingCartDTO
     * @return
     */
    @PostMapping("/add")
    @ApiOperation("ショッピングカート追加")
    public Result add(@RequestBody ShoppingCartDTO shoppingCartDTO){
        log.info("ショッピングカート追加，商品情報：{}",shoppingCartDTO);
        shoppingCartService.addShoppingCart(shoppingCartDTO);
        return Result.success();
    }

    /**
     * ショッピングカート表示
     * @return
     */
    @GetMapping("/list")
    @ApiOperation("ショッピングカート表示")
    public Result<List<ShoppingCart>> list(){
        List<ShoppingCart> list = shoppingCartService.showShoppingCart();
        return Result.success(list);
    }

    /**
     * ショッピングカートクリア
     * @return
     */
    @DeleteMapping("/clean")
    @ApiOperation("ショッピングカートクリア")
    public Result clean(){
        shoppingCartService.cleanShoppingCart();
        return Result.success();
    }

    /**
     * ショッピングカートから商品を削除
     * @param shoppingCartDTO
     * @return
     */
    @PostMapping("/sub")
    @ApiOperation("ショッピングカートから商品を削除")
    public Result sub(@RequestBody ShoppingCartDTO shoppingCartDTO){
        log.info("ショッピングカートから商品を削除，商品：{}", shoppingCartDTO);
        shoppingCartService.subShoppingCart(shoppingCartDTO);
        return Result.success();
    }
}
