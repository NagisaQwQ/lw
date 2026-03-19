package com.ruoyi.web.controller.util;

import com.alibaba.fastjson2.JSON;
import com.google.common.collect.Maps;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.utils.StringUtils;
import com.ruoyi.system.domain.Orders;
import com.ruoyi.system.domain.OrdersFeature;
import com.ruoyi.system.domain.ServiceItem;
import com.ruoyi.system.enums.OrderStatusEnum;
import com.ruoyi.system.service.IServiceItemService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.web.controller.vo.orders.OrdersVO;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
public class OrderConvert {

    @Resource
    private ISysUserService sysUserService;

    @Resource
    private IServiceItemService serviceItemService;


    public void orderListFill(List<OrdersVO> resultList){
        // 接单人查询
        List<Long> userIdList = resultList.stream().map(OrdersVO::getOrderUserId).collect(Collectors.toList());
        Map<Long, String> userMap = Optional.ofNullable(userIdList)
                .filter(CollectionUtils::isNotEmpty)
                .map(sysUserService::selectUserByIdList)
                .filter(CollectionUtils::isNotEmpty)
                .map(sysUserList -> sysUserList.stream().collect(Collectors.toMap(SysUser::getUserId, SysUser::getUserName)))
                .orElse(Maps.newHashMap());

        //服务项目查询
        List<Long> serviceItemIdList = resultList.stream().map(OrdersVO::getServiceItemId).collect(Collectors.toList());
        Map<Long, String> serviceItemMap = Optional.ofNullable(serviceItemIdList)
                .filter(CollectionUtils::isNotEmpty)
                .map(serviceItemService::selectServiceItemByIdList)
                .filter(CollectionUtils::isNotEmpty)
                .map(serviceItemList -> serviceItemList.stream().collect(Collectors.toMap(ServiceItem::getId, ServiceItem::getTitle)))
                .orElse(Maps.newHashMap());

        for (OrdersVO ordersVO : resultList) {
            ordersVO.setServiceItemName(Optional.ofNullable(ordersVO.getServiceItemId()).map(serviceItemMap::get).orElse(""));
            ordersVO.setOrderUserName(Optional.ofNullable(ordersVO.getOrderUserId()).map(userMap::get).orElse(""));
        }
    }

    public static OrdersVO toOrdersVO(Orders orders) {
        if (orders == null) {
            return null;
        }
        OrdersVO ordersVO = new OrdersVO();
        ordersVO.setId(orders.getId());
        ordersVO.setTitle(orders.getTitle());
        ordersVO.setGame(orders.getGame());
        ordersVO.setArea(orders.getArea());
        ordersVO.setAmount(orders.getAmount());
        ordersVO.setDeposit(orders.getDeposit());
        ordersVO.setTimeLimit(orders.getTimeLimit());
        ordersVO.setContactName(orders.getContactName());
        ordersVO.setContactMobile(orders.getContactMobile());
        ordersVO.setFeature(orders.getFeature());
        ordersVO.setGmtCreate(orders.getGmtCreate());
        ordersVO.setGmtModify(orders.getGmtModify());
        ordersVO.setDeleted(orders.getDeleted());
        ordersVO.setStatus(orders.getStatus());
        ordersVO.setOrderUserId(orders.getOrderUserId());
        ordersVO.setServiceItemId(orders.getServiceItemId());
        if (StringUtils.isNotBlank(orders.getFeature())){
            OrdersFeature ordersFeature = JSON.parseObject(orders.getFeature(), OrdersFeature.class);
            ordersVO.setFinishTime(ordersFeature.getFinishTime());
            ordersVO.setConfirmTime(ordersFeature.getConfirmTime());
        }
        return ordersVO;
    }
}
