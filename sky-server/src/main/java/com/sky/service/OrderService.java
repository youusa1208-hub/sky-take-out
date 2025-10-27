package com.sky.service;

import com.sky.dto.*;
import com.sky.result.PageResult;
import com.sky.vo.OrderPaymentVO;
import com.sky.vo.OrderStatisticsVO;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;

public interface OrderService {
    /**
     * ユーザー注文
     * @param ordersSubmitDTO
     * @return
     */
    OrderSubmitVO submitOrder(OrdersSubmitDTO ordersSubmitDTO);

    /**
     * 注文支払い
     * @param ordersPaymentDTO
     * @return
     */
    OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO) throws Exception;

    /**
     * 支払い成功、注文ステータス編集
     * @param outTradeNo
     */
    void paySuccess(String outTradeNo);

    /**
     * ユーザー端注文ページング検索
     * @param page
     * @param pageSize
     * @param status
     * @return
     */
    PageResult pageQuery4User(int page, int pageSize, Integer status);

    /**
     * 注文明細を検索
     * @param id
     * @return
     */
    OrderVO details(Long id);

    /**
     * ユーザー注文キャンセル
     * @param id
     */
    void userCancelById(Long id) throws Exception;

    /**
     * もう一度注文
     * @param id
     */
    void repetition(Long id);

    /**
     * 条件検索注文
     * @param ordersPageQueryDTO
     * @return
     */
    PageResult conditionSearch(OrdersPageQueryDTO ordersPageQueryDTO);

    /**
     * 各ステータスの注文数統計
     * @return
     */
    OrderStatisticsVO statistics();

    /**
     * 注文受付
     *
     * @param ordersConfirmDTO
     */
    void confirm(OrdersConfirmDTO ordersConfirmDTO);

    /**
     * 注文拒否
     *
     * @param ordersRejectionDTO
     */
    void rejection(OrdersRejectionDTO ordersRejectionDTO) throws Exception;

    /**
     * 店舗注文キャンセル
     *
     * @param ordersCancelDTO
     */
    void cancel(OrdersCancelDTO ordersCancelDTO) throws Exception;

    /**
     * 注文配達
     *
     * @param id
     */
    void delivery(Long id);

    /**
     * 注文完了
     *
     * @param id
     */
    void complete(Long id);

    /**
     * 顧客注文催促
     * @param id
     */
    void reminder(Long id);
}
