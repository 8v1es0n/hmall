package com.hmall.common.constants;

public interface MqConstants {
    /**
     * 支付相关交换机、队列与路由键
     */
    String PAY_EXCHANGE_NAME = "pay.direct";
    String PAY_SUCCESS_QUEUE_NAME = "pay.success.queue";
    String PAY_SUCCESS_KEY = "pay.success";

    /**
     * 交易/下单相关交换机、队列与路由键
     */
    String TRADE_EXCHANGE_NAME = "trade.topic";
    String CART_CLEAR_QUEUE_NAME = "cart.clear.queue";
    String ORDER_CREATE_KEY = "order.create";
}
