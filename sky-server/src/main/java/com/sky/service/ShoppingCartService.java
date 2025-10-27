package com.sky.service;

import com.sky.dto.ShoppingCartDTO;
import com.sky.entity.ShoppingCart;

import java.util.List;

public interface ShoppingCartService {

    /**
     * ショッピングカートに追加
     * @param shoppingCartDTO
     */
    void addShoppingCart(ShoppingCartDTO shoppingCartDTO);

    /**
     * ショッピングカートを表示
     * @return
     */
    List<ShoppingCart> showShoppingCart();

    /**
     * ショッピングカートをクリア
     */
    void cleanShoppingCart();

    /**
     * ショッピングカートから商品を削除
     * @param shoppingCartDTO
     */
    void subShoppingCart(ShoppingCartDTO shoppingCartDTO);
}
