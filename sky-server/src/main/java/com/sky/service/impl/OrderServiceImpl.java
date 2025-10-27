package com.sky.service.impl;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.github.pagehelper.Page;
import com.github.pagehelper.PageHelper;
import com.sky.constant.MessageConstant;
import com.sky.context.BaseContext;
import com.sky.dto.*;
import com.sky.entity.*;
import com.sky.exception.AddressBookBusinessException;
import com.sky.exception.OrderBusinessException;
import com.sky.exception.ShoppingCartBusinessException;
import com.sky.mapper.*;
import com.sky.result.PageResult;
import com.sky.service.OrderService;
import com.sky.utils.HttpClientUtil;
import com.sky.utils.WeChatPayUtil;
import com.sky.vo.OrderPaymentVO;
import com.sky.vo.OrderStatisticsVO;
import com.sky.vo.OrderSubmitVO;
import com.sky.vo.OrderVO;
import com.sky.websocket.WebSocketServer;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@Slf4j
public class OrderServiceImpl implements OrderService {

    @Autowired
    private OrderMapper orderMapper;
    @Autowired
    private OrderDetailMapper orderDetailMapper;
    @Autowired
    private AddressBookMapper addressBookMapper;
    @Autowired
    private ShoppingCartMapper shoppingCartMapper;
    @Autowired
    private UserMapper userMapper;
    @Autowired
    private WeChatPayUtil weChatPayUtil;
    @Autowired
    private WebSocketServer webSocketServer;

    /**
     * ユーザー注文
     * @param ordersSubmitDTO
     * @return
     */
    @Transactional
    public OrderSubmitVO submitOrder(OrdersSubmitDTO ordersSubmitDTO) {

        //1. 各種ビジネス例外を処理（住所帳が空、ショッピングカートデータが空）
        AddressBook addressBook = addressBookMapper.getById(ordersSubmitDTO.getAddressBookId());
        if(addressBook == null){
            //ビジネス例外をスロー
            throw new AddressBookBusinessException(MessageConstant.ADDRESS_BOOK_IS_NULL);
        }

        //ユーザーの配送先住所が配送範囲外かどうかを確認
        //checkOutOfRange(addressBook.getCityName() + addressBook.getDistrictName() + addressBook.getDetail());

        //現在のユーザーのショッピングカートデータを検索
        Long userId = BaseContext.getCurrentId();

        ShoppingCart shoppingCart = new ShoppingCart();
        shoppingCart.setUserId(userId);
        List<ShoppingCart> shoppingCartList = shoppingCartMapper.list(shoppingCart);

        if(shoppingCartList == null || shoppingCartList.size() == 0){
            //ビジネス例外をスロー
            throw new ShoppingCartBusinessException(MessageConstant.SHOPPING_CART_IS_NULL);
        }

        //2. 注文テーブルに1件のデータを挿入
        Orders orders = new Orders();
        BeanUtils.copyProperties(ordersSubmitDTO, orders);
        orders.setOrderTime(LocalDateTime.now());
        orders.setPayStatus(Orders.UN_PAID);
        orders.setStatus(Orders.PENDING_PAYMENT);
        orders.setNumber(String.valueOf(System.currentTimeMillis()));
        orders.setAddress(addressBook.getDetail());
        orders.setPhone(addressBook.getPhone());
        orders.setConsignee(addressBook.getConsignee());
        orders.setUserId(userId);

        orderMapper.insert(orders);

        List<OrderDetail> orderDetailList = new ArrayList<>();
        //3. 注文明細テーブルにn件のデータを挿入
        for (ShoppingCart cart : shoppingCartList) {
            OrderDetail orderDetail = new OrderDetail();//注文明細
            BeanUtils.copyProperties(cart, orderDetail);
            orderDetail.setOrderId(orders.getId());//現在の注文明細に関連する注文idを設定
            orderDetailList.add(orderDetail);
        }

        orderDetailMapper.insertBatch(orderDetailList);

        //4. 現在のユーザーのショッピングカートデータをクリア
        shoppingCartMapper.deleteByUserId(userId);

        //5. VOをカプセル化して結果を返却
        OrderSubmitVO orderSubmitVO = OrderSubmitVO.builder()
                .id(orders.getId())
                .orderTime(orders.getOrderTime())
                .orderNumber(orders.getNumber())
                .orderAmount(orders.getAmount())
                .build();

        return orderSubmitVO;
    }

//    @Value("${sky.shop.address}")
//    private String shopAddress;
//
//    @Value("${sky.baidu.ak}")
//    private String ak;

    /**
     * 顧客の配送先住所が配送範囲外かどうかを確認
     * @param address
     */
//    private void checkOutOfRange(String address) {
//        Map map = new HashMap();
//        map.put("address",shopAddress);
//        map.put("output","json");
//        map.put("ak",ak);
//
//        //店舗の緯度経度座標を取得
//        String shopCoordinate = HttpClientUtil.doGet("https://api.map.baidu.com/geocoding/v3", map);
//
//        JSONObject jsonObject = JSON.parseObject(shopCoordinate);
//        if(!jsonObject.getString("status").equals("0")){
//            throw new OrderBusinessException("店舗住所解析失敗");
//        }
//
//        //データ解析
//        JSONObject location = jsonObject.getJSONObject("result").getJSONObject("location");
//        String lat = location.getString("lat");
//        String lng = location.getString("lng");
//        //店舗緯度経度座標
//        String shopLngLat = lat + "," + lng;
//
//        map.put("address",address);
//        //ユーザー配送先住所の緯度経度座標を取得
//        String userCoordinate = HttpClientUtil.doGet("https://api.map.baidu.com/geocoding/v3", map);
//
//        jsonObject = JSON.parseObject(userCoordinate);
//        if(!jsonObject.getString("status").equals("0")){
//            throw new OrderBusinessException("配送先住所解析失敗");
//        }
//
//        //データ解析
//        location = jsonObject.getJSONObject("result").getJSONObject("location");
//        lat = location.getString("lat");
//        lng = location.getString("lng");
//        //ユーザー配送先住所緯度経度座標
//        String userLngLat = lat + "," + lng;
//
//        map.put("origin",shopLngLat);
//        map.put("destination",userLngLat);
//        map.put("steps_info","0");
//
//        //ルート計画
//        String json = HttpClientUtil.doGet("https://api.map.baidu.com/directionlite/v1/driving", map);
//
//        jsonObject = JSON.parseObject(json);
//        if(!jsonObject.getString("status").equals("0")){
//            throw new OrderBusinessException("配送ルート計画失敗");
//        }
//
//        //データ解析
//        JSONObject result = jsonObject.getJSONObject("result");
//        JSONArray jsonArray = (JSONArray) result.get("routes");
//        Integer distance = (Integer) ((JSONObject) jsonArray.get(0)).get("distance");
//
//        if(distance > 5000){
//            //配送距離が5000メートルを超える
//            throw new OrderBusinessException("配送範囲超過");
//        }
//    }

    /**
     * 注文支払い
     *
     * @param ordersPaymentDTO
     * @return
     */
    public OrderPaymentVO payment(OrdersPaymentDTO ordersPaymentDTO) throws Exception {
        // 現在ログインユーザーid
        Long userId = BaseContext.getCurrentId();
        User user = userMapper.getById(userId);

        //WeChat支払いインターフェースを呼び出し、事前支払い取引単を生成
//        JSONObject jsonObject = weChatPayUtil.pay(
//                ordersPaymentDTO.getOrderNumber(), //店注文番号
//                new BigDecimal(0.01), //支払い金額、単位  元
//                "出前注文", //商品説明
//                user.getOpenid() //WeChatユーザーのopenid
//        );
        //個人アカウントは支払いできないため、WeChat支払い方式を直接スキップ
        JSONObject jsonObject = new JSONObject();

        if (jsonObject.getString("code") != null && jsonObject.getString("code").equals("ORDERPAID")) {
            throw new OrderBusinessException("この注文は支払い済みです");
        }

        OrderPaymentVO vo = jsonObject.toJavaObject(OrderPaymentVO.class);
        vo.setPackageStr(jsonObject.getString("package"));

        return vo;
    }

    /**
     * 支払い成功、注文状態を編集
     *
     * @param outTradeNo
     */
    public void paySuccess(String outTradeNo) {
        // 現在ログインユーザーid
        Long userId = BaseContext.getCurrentId();

        // 注文番号で現在のユーザーの注文を検索
        Orders ordersDB = orderMapper.getByNumberAndUserId(outTradeNo, userId);

        // 注文idで注文の状態、支払い方法、支払い状態、精算時間を編集
        Orders orders = Orders.builder()
                .id(ordersDB.getId())
                .status(Orders.TO_BE_CONFIRMED)
                .payStatus(Orders.PAID)
                .checkoutTime(LocalDateTime.now())
                .build();

        orderMapper.update(orders);

        //websocketを通じてクライアントブラウザにメッセージをプッシュ type orderId content
        Map map = new HashMap();
        map.put("type",1); // 1は注文通知 2は顧客注文催促
        map.put("orderId",ordersDB.getId());
        map.put("content","注文番号：" + outTradeNo);

        String json = JSON.toJSONString(map);
        webSocketServer.sendToAllClient(json);
    }

    /**
     * ユーザー端注文ページング検索
     *
     * @param pageNum
     * @param pageSize
     * @param status
     * @return
     */
    public PageResult pageQuery4User(int pageNum, int pageSize, Integer status) {
        // ページング設定
        PageHelper.startPage(pageNum, pageSize);

        OrdersPageQueryDTO ordersPageQueryDTO = new OrdersPageQueryDTO();
        ordersPageQueryDTO.setUserId(BaseContext.getCurrentId());
        ordersPageQueryDTO.setStatus(status);

        // ページング条件検索
        Page<Orders> page = orderMapper.pageQuery(ordersPageQueryDTO);

        List<OrderVO> list = new ArrayList();

        // 注文明細を検索し、OrderVOにカプセル化して応答
        if (page != null && page.getTotal() > 0) {
            for (Orders orders : page) {
                Long orderId = orders.getId();// 订单id

                // 注文明細を検索
                List<OrderDetail> orderDetails = orderDetailMapper.getByOrderId(orderId);

                OrderVO orderVO = new OrderVO();
                BeanUtils.copyProperties(orders, orderVO);
                orderVO.setOrderDetailList(orderDetails);

                list.add(orderVO);
            }
        }
        return new PageResult(page.getTotal(), list);
    }

    /**
     * 注文明細を検索
     *
     * @param id
     * @return
     */
    public OrderVO details(Long id) {
        // idで注文を検索
        Orders orders = orderMapper.getById(id);

        // 該注文に対応する料理/セットメニュー明細を検索
        List<OrderDetail> orderDetailList = orderDetailMapper.getByOrderId(orders.getId());

        // 該注文およびその明細をOrderVOにカプセル化して返却
        OrderVO orderVO = new OrderVO();
        BeanUtils.copyProperties(orders, orderVO);
        orderVO.setOrderDetailList(orderDetailList);

        return orderVO;
    }

    /**
     * ユーザー注文キャンセル
     *
     * @param id
     */
    public void userCancelById(Long id) throws Exception {
        // idで注文を検索
        Orders ordersDB = orderMapper.getById(id);

        // 注文が存在するか検証
        if (ordersDB == null) {
            throw new OrderBusinessException(MessageConstant.ORDER_NOT_FOUND);
        }

        //注文状態 1支払い待ち 2受注待ち 3受注済み 4配達中 5完了済み 6キャンセル済み
        if (ordersDB.getStatus() > 2) {
            throw new OrderBusinessException(MessageConstant.ORDER_STATUS_ERROR);
        }

        Orders orders = new Orders();
        orders.setId(ordersDB.getId());

        // 注文が受注待ち状態でキャンセルする場合は、返金が必要
        if (ordersDB.getStatus().equals(Orders.TO_BE_CONFIRMED)) {
            //WeChat支払い返金インターフェースを呼び出し
            weChatPayUtil.refund(
                    ordersDB.getNumber(), //店注文番号
                    ordersDB.getNumber(), //店返金番号
                    new BigDecimal(0.01),//返金金額，単位 元
                    new BigDecimal(0.01));//元注文金額

            //支払い状態を返金に編集
            orders.setPayStatus(Orders.REFUND);
        }

        // 注文状態、キャンセル理由、キャンセル時間を編集
        orders.setStatus(Orders.CANCELLED);
        orders.setCancelReason("ユーザーキャンセル");
        orders.setCancelTime(LocalDateTime.now());
        orderMapper.update(orders);
    }

    /**
     * もう一度注文
     *
     * @param id
     */
    public void repetition(Long id) {
        // 現在のユーザーidを検索
        Long userId = BaseContext.getCurrentId();

        // 注文idで現在の注文明細を検索
        List<OrderDetail> orderDetailList = orderDetailMapper.getByOrderId(id);

        // 注文明細オブジェクトをショッピングカートオブジェクトに変換
        List<ShoppingCart> shoppingCartList = orderDetailList.stream().map(x -> {
            ShoppingCart shoppingCart = new ShoppingCart();

            // 元注文明細の料理情報をショッピングカートオブジェクトに再コピー
            BeanUtils.copyProperties(x, shoppingCart, "id");
            shoppingCart.setUserId(userId);
            shoppingCart.setCreateTime(LocalDateTime.now());

            return shoppingCart;
        }).collect(Collectors.toList());

        // ショッピングカートオブジェクトを一括でデータベースに追加
        shoppingCartMapper.insertBatch(shoppingCartList);
    }

    /**
     * 注文検索
     *
     * @param ordersPageQueryDTO
     * @return
     */
    public PageResult conditionSearch(OrdersPageQueryDTO ordersPageQueryDTO) {
        PageHelper.startPage(ordersPageQueryDTO.getPage(), ordersPageQueryDTO.getPageSize());

        Page<Orders> page = orderMapper.pageQuery(ordersPageQueryDTO);

        // 部分注文状態は、注文料理情報を追加で返却する必要があり、OrdersをOrderVOに変換
        List<OrderVO> orderVOList = getOrderVOList(page);

        return new PageResult(page.getTotal(), orderVOList);
    }

    private List<OrderVO> getOrderVOList(Page<Orders> page) {
        // 注文料理情報を返却する必要があり、カスタムOrderVO応答結果
        List<OrderVO> orderVOList = new ArrayList<>();

        List<Orders> ordersList = page.getResult();
        if (!CollectionUtils.isEmpty(ordersList)) {
            for (Orders orders : ordersList) {
                // 共通フィールドをOrderVOにコピー
                OrderVO orderVO = new OrderVO();
                BeanUtils.copyProperties(orders, orderVO);
                String orderDishes = getOrderDishesStr(orders);

                // 注文料理情報をorderVOにカプセル化して、orderVOListに追加
                orderVO.setOrderDishes(orderDishes);
                orderVOList.add(orderVO);
            }
        }
        return orderVOList;
    }

    /**
     * 注文idで料理情報を文字列として取得
     *
     * @param orders
     * @return
     */
    private String getOrderDishesStr(Orders orders) {
        // 注文料理明細情報を検索（注文中の料理と数量）
        List<OrderDetail> orderDetailList = orderDetailMapper.getByOrderId(orders.getId());

        // 各注文料理情報を文字列に結合（形式：宮保鶏丁*3；）
        List<String> orderDishList = orderDetailList.stream().map(x -> {
            String orderDish = x.getName() + "*" + x.getNumber() + ";";
            return orderDish;
        }).collect(Collectors.toList());

        // 該注文に対応するすべての料理情報を結合
        return String.join("", orderDishList);
    }

    /**
     * 各状態の注文数を統計
     *
     * @return
     */
    public OrderStatisticsVO statistics() {
        // 状態により、受注待ち、配達待ち、配達中の注文数をそれぞれ検索
        Integer toBeConfirmed = orderMapper.countStatus(Orders.TO_BE_CONFIRMED);
        Integer confirmed = orderMapper.countStatus(Orders.CONFIRMED);
        Integer deliveryInProgress = orderMapper.countStatus(Orders.DELIVERY_IN_PROGRESS);

        // 検索したデータをorderStatisticsVOにカプセル化して応答
        OrderStatisticsVO orderStatisticsVO = new OrderStatisticsVO();
        orderStatisticsVO.setToBeConfirmed(toBeConfirmed);
        orderStatisticsVO.setConfirmed(confirmed);
        orderStatisticsVO.setDeliveryInProgress(deliveryInProgress);
        return orderStatisticsVO;
    }

    /**
     * 注文受付
     *
     * @param ordersConfirmDTO
     */
    public void confirm(OrdersConfirmDTO ordersConfirmDTO) {
        Orders orders = Orders.builder()
                .id(ordersConfirmDTO.getId())
                .status(Orders.CONFIRMED)
                .build();

        orderMapper.update(orders);
    }

    /**
     * 注文拒否
     *
     * @param ordersRejectionDTO
     */
    public void rejection(OrdersRejectionDTO ordersRejectionDTO) throws Exception {
        // idで注文を検索
        Orders ordersDB = orderMapper.getById(ordersRejectionDTO.getId());

        // 注文が存在し、状態が2（受注待ち）の場合のみ注文拒否可能
        if (ordersDB == null || !ordersDB.getStatus().equals(Orders.TO_BE_CONFIRMED)) {
            throw new OrderBusinessException(MessageConstant.ORDER_STATUS_ERROR);
        }

        //支払い状態
        Integer payStatus = ordersDB.getPayStatus();
        if (payStatus == Orders.PAID) {
            //ユーザーが支払い済み、返金が必要
            String refund = weChatPayUtil.refund(
                    ordersDB.getNumber(),
                    ordersDB.getNumber(),
                    new BigDecimal(0.01),
                    new BigDecimal(0.01));
            log.info("返金申請：{}", refund);
        }

        // 注文拒否は返金が必要、注文idで注文状態、拒否理由、キャンセル時間を編集
        Orders orders = new Orders();
        orders.setId(ordersDB.getId());
        orders.setStatus(Orders.CANCELLED);
        orders.setRejectionReason(ordersRejectionDTO.getRejectionReason());
        orders.setCancelTime(LocalDateTime.now());

        orderMapper.update(orders);
    }

    /**
     * 注文キャンセル
     *
     * @param ordersCancelDTO
     */
    public void cancel(OrdersCancelDTO ordersCancelDTO) throws Exception {
        // idで注文を検索
        Orders ordersDB = orderMapper.getById(ordersCancelDTO.getId());

        //支払い状態
        Integer payStatus = ordersDB.getPayStatus();
        if (payStatus == 1) {
            //ユーザーが支払い済み、返金が必要
            String refund = weChatPayUtil.refund(
                    ordersDB.getNumber(),
                    ordersDB.getNumber(),
                    new BigDecimal(0.01),
                    new BigDecimal(0.01));
            log.info("返金申請：{}", refund);
        }

        // 管理端注文キャンセルは返金が必要、注文idで注文状態、キャンセル理由、キャンセル時間を編集
        Orders orders = new Orders();
        orders.setId(ordersCancelDTO.getId());
        orders.setStatus(Orders.CANCELLED);
        orders.setCancelReason(ordersCancelDTO.getCancelReason());
        orders.setCancelTime(LocalDateTime.now());
        orderMapper.update(orders);
    }

    /**
     * 注文配達
     *
     * @param id
     */
    public void delivery(Long id) {
        // idで注文を検索
        Orders ordersDB = orderMapper.getById(id);

        // 注文が存在し、状態が3であるか検証
        if (ordersDB == null || !ordersDB.getStatus().equals(Orders.CONFIRMED)) {
            throw new OrderBusinessException(MessageConstant.ORDER_STATUS_ERROR);
        }

        Orders orders = new Orders();
        orders.setId(ordersDB.getId());
        // 注文状態を編集、状態を配達中に変更
        orders.setStatus(Orders.DELIVERY_IN_PROGRESS);

        orderMapper.update(orders);
    }

    /**
     * 注文完了
     *
     * @param id
     */
    public void complete(Long id) {
        // idで注文を検索
        Orders ordersDB = orderMapper.getById(id);

        // 注文が存在し、状態が4であるか検証
        if (ordersDB == null || !ordersDB.getStatus().equals(Orders.DELIVERY_IN_PROGRESS)) {
            throw new OrderBusinessException(MessageConstant.ORDER_STATUS_ERROR);
        }

        Orders orders = new Orders();
        orders.setId(ordersDB.getId());
        // 注文状態を編集、状態を完了に変更
        orders.setStatus(Orders.COMPLETED);
        orders.setDeliveryTime(LocalDateTime.now());

        orderMapper.update(orders);
    }

    /**
     * 顧客注文催促
     * @param id
     */
    public void reminder(Long id) {
        // idで注文を検索
        Orders ordersDB = orderMapper.getById(id);

        // 注文が存在するか検証
        if (ordersDB == null) {
            throw new OrderBusinessException(MessageConstant.ORDER_STATUS_ERROR);
        }

        Map map = new HashMap();
        map.put("type",2); //1は注文通知 2は顧客注文催促
        map.put("orderId",id);
        map.put("content","注文番号：" + ordersDB.getNumber());

        //websocketを通じてクライアントブラウザにメッセージをプッシュ
        webSocketServer.sendToAllClient(JSON.toJSONString(map));
    }
}
