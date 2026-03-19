package com.ruoyi.web.controller.vo.orders;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;
import lombok.Data;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;

import java.util.Date;

/**
 * 订单对象 orders
 * 
 * @author ruoyi
 * @date 2026-03-02
 */
@Data
public class OrdersVO{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 订单标题 */
    private String title;

    /** 游戏名称 */
    private Long game;

    /** 游戏区服 */
    private String area;

    /** 订单价格 */
    private Long amount;

    /** 代练保证金 */
    private Long deposit;

    /** 代练时限 */
    private Long timeLimit;

    /** 联系人 */
    private String contactName;

    /** 联系人电话 */
    private String contactMobile;

    /** 扩展信息 */
    private String feature;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date gmtCreate;

    /** 订单接受时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date confirmTime;

    /** 代练完成时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date finishTime;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    private Date gmtModify;

    /** 删除标记 */
    private String deleted;

    /** 订单状态 */
    private Long status;

    /**
     * 接单人名称
     */
    private String orderUserName;

    /**
     * 接单人id
     */
    private Long orderUserId;

    /**
     * 服务项目id
     */
    private Long serviceItemId;

    /**
     * 服务项目名称
     */
    private String serviceItemName;

}
