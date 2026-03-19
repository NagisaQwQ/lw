package com.ruoyi.system.domain;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * @see Orders 的feature属性
 */
@Data
public class OrdersFeature implements Serializable {

    /**
     * 订单接受时间
     */
    private Date confirmTime;

    /**
     * 代练完成时间
     */
    private Date finishTime;
}
