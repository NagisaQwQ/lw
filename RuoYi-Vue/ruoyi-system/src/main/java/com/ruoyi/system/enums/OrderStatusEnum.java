package com.ruoyi.system.enums;

import lombok.Getter;

/**
 * 订单状态
 */
@Getter
public enum  OrderStatusEnum {
    NEW(1, "新订单"),
    CONFIRM(2, "订单接受"),
    FINISH(3, "代练完成"),
    END(4, "已结束"),
    DELETE(5, "已删除");

    private final long code;

    private final String desc;

    private OrderStatusEnum (long code, String desc){
        this.code = code;
        this.desc = desc;
    }

    public static String getDesc(long code){
        for (OrderStatusEnum orderStatusEnum : OrderStatusEnum.values()) {
            if (orderStatusEnum.code == code){
                return orderStatusEnum.desc;
            }
        }
        return "";
    }

}
