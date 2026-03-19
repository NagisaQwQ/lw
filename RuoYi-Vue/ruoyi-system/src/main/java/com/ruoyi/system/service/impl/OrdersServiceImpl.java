package com.ruoyi.system.service.impl;

import java.util.Date;
import java.util.List;
import java.util.Objects;

import com.alibaba.fastjson2.JSON;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.OrdersFeature;
import com.ruoyi.system.enums.OrderStatusEnum;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.OrdersMapper;
import com.ruoyi.system.domain.Orders;
import com.ruoyi.system.service.IOrdersService;

import javax.annotation.Resource;

/**
 * 订单Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-02
 */
@Service
public class OrdersServiceImpl implements IOrdersService 
{
    @Resource
    private OrdersMapper ordersMapper;

    /**
     * 查询订单
     * 
     * @param id 订单主键
     * @return 订单
     */
    @Override
    public Orders selectOrdersById(Long id)
    {
        return ordersMapper.selectOrdersById(id);
    }

    /**
     * 查询订单列表
     * 
     * @param orders 订单
     * @return 订单
     */
    @Override
    public List<Orders> selectOrdersList(Orders orders)
    {
        return ordersMapper.selectOrdersList(orders);
    }

    /**
     * 新增订单
     * 
     * @param orders 订单
     * @return 结果
     */
    @Override
    public int insertOrders(Orders orders)
    {
        orders.setStatus(OrderStatusEnum.NEW.getCode());
        return ordersMapper.insertOrders(orders);
    }

    /**
     * 修改订单
     * 
     * @param orders 订单
     * @return 结果
     */
    @Override
    public int updateOrders(Orders orders)
    {
        Orders selectOrdersById = ordersMapper.selectOrdersById(orders.getId());
        if (!Objects.equals(OrderStatusEnum.NEW.getCode(),selectOrdersById.getStatus())){
            throw new RuntimeException("该订单已不可修改");
        }
        return ordersMapper.updateOrders(orders);
    }

    @Override
    public int confirmOrders(Orders orders) {
        Orders selectOrdersById = ordersMapper.selectOrdersById(orders.getId());
        if (!Objects.equals(OrderStatusEnum.NEW.getCode(),selectOrdersById.getStatus())){
            throw new RuntimeException("该订单已被接受");
        }
        Orders update = new Orders();
        update.setId(orders.getId());
        update.setOrderUserId(orders.getOrderUserId());
        update.setStatus(OrderStatusEnum.CONFIRM.getCode());
        OrdersFeature ordersFeature = null;
        if (StringUtils.isNotBlank(orders.getFeature())){
            ordersFeature = JSON.parseObject(selectOrdersById.getFeature(), OrdersFeature.class);
        } else {
            ordersFeature = new OrdersFeature();
        }
        // 确认时间
        ordersFeature.setConfirmTime(new Date());
        update.setFeature(JSON.toJSONString(ordersFeature));
        return ordersMapper.updateOrders(update);
    }

    @Override
    public int finishOrders(Orders orders) {
        Orders update = new Orders();
        update.setId(orders.getId());
        update.setStatus(OrderStatusEnum.FINISH.getCode());
        Orders selectOrdersById = ordersMapper.selectOrdersById(orders.getId());
        OrdersFeature ordersFeature = null;
        if (StringUtils.isNotBlank(orders.getFeature())){
            ordersFeature = JSON.parseObject(selectOrdersById.getFeature(), OrdersFeature.class);
        } else {
            ordersFeature = new OrdersFeature();
        }
        // 结束时间
        ordersFeature.setFinishTime(new Date());
        update.setFeature(JSON.toJSONString(ordersFeature));
        return ordersMapper.updateOrders(update);
    }

    @Override
    public int endOrders(Orders orders) {
        Orders update = new Orders();
        update.setId(orders.getId());
        update.setStatus(OrderStatusEnum.END.getCode());
        return ordersMapper.updateOrders(update);
    }

    /**
     * 批量删除订单
     * 
     * @param ids 需要删除的订单主键
     * @return 结果
     */
    @Override
    public int deleteOrdersByIds(Long[] ids)
    {
        for (Long id : ids) {
            Orders selectOrdersById = ordersMapper.selectOrdersById(id);
            if (!Objects.equals(OrderStatusEnum.NEW.getCode(),selectOrdersById.getStatus())){
                throw new RuntimeException("该订单已被接受不可删除");
            }
        }
        return ordersMapper.deleteOrdersByIds(ids);
    }

    /**
     * 删除订单信息
     * 
     * @param id 订单主键
     * @return 结果
     */
    @Override
    public int deleteOrdersById(Long id)
    {
        return ordersMapper.deleteOrdersById(id);
    }
}
