package com.mall.common.result;

public enum ResultCode {
    FORBIDDEN(403, "无权限访问"),
    SERVICE_BUSY(9001, "商品服务繁忙，请稍后重试"),

    // 用户相关 1xxx
    USER_NOT_FOUND(1001, "用户不存在"),
    USER_EXISTS(1002, "用户名已存在"),
    PASSWORD_ERROR(1003, "密码错误"),

    // 商品相关 2xxx
    PRODUCT_NOT_FOUND(2001, "商品不存在"),
    STOCK_INSUFFICIENT(2002, "库存不足"),

    // 订单相关 3xxx
    ORDER_NOT_FOUND(3001, "订单不存在"),
    ORDER_DUPLICATE(3002, "订单重复提交"),
    ORDER_STATUS_ERROR(3003, "订单状态异常"),

    // 支付相关 4xxx
    PAYMENT_NOT_FOUND(4001, "支付记录不存在"),
    PAYMENT_FAILED(4002, "支付失败");

    private final int code;
    private final String message;

    ResultCode(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() { return code; }
    public String getMessage() { return message; }
}
