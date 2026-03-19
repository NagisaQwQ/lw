package com.ruoyi.system.domain;

import java.util.Date;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.apache.commons.lang3.builder.ToStringBuilder;
import org.apache.commons.lang3.builder.ToStringStyle;
import com.ruoyi.common.annotation.Excel;
import com.ruoyi.common.core.domain.BaseEntity;

/**
 * 订单对象 orders
 * 
 * @author ruoyi
 * @date 2026-03-02
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class Orders extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    /** $column.columnComment */
    private Long id;

    /** 订单标题 */
    @Excel(name = "订单标题")
    private String title;

    /** 游戏名称 */
    @Excel(name = "游戏名称")
    private Long game;

    /** 游戏区服 */
    @Excel(name = "游戏区服")
    private String area;

    /** 订单价格 */
    @Excel(name = "订单价格")
    private Long amount;

    /** 代练保证金 */
    @Excel(name = "代练保证金")
    private Long deposit;

    /** 代练时限 */
    @Excel(name = "代练时限")
    private Long timeLimit;

    /** 联系人 */
    @Excel(name = "联系人")
    private String contactName;

    /** 联系人电话 */
    @Excel(name = "联系人电话")
    private String contactMobile;

    /** 扩展信息 */
    @Excel(name = "扩展信息")
    private String feature;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date gmtCreate;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd HH:mm:ss")
    private Date gmtModify;

    /** 删除标记 */
    @Excel(name = "删除标记")
    private String deleted;

    /** 订单状态 */
    @Excel(name = "订单状态")
    private Long status;

    @Excel(name = "接单人")
    private Long orderUserId;

    @Excel(name = "服务项目")
    private Long serviceItemId;
}
