package com.ruoyi.web.controller.order;

import com.google.common.collect.Maps;
import com.ruoyi.common.annotation.Log;
import com.ruoyi.common.core.controller.BaseController;
import com.ruoyi.common.core.domain.AjaxResult;
import com.ruoyi.common.core.domain.entity.SysUser;
import com.ruoyi.common.core.page.TableDataInfo;
import com.ruoyi.common.enums.BusinessType;
import com.ruoyi.common.utils.poi.ExcelUtil;
import com.ruoyi.system.domain.Orders;
import com.ruoyi.system.domain.ServiceItem;
import com.ruoyi.system.enums.OrderStatusEnum;
import com.ruoyi.system.service.IOrdersService;
import com.ruoyi.system.service.IServiceItemService;
import com.ruoyi.system.service.ISysUserService;
import com.ruoyi.web.controller.util.OrderConvert;
import com.ruoyi.web.controller.vo.orders.OrdersVO;
import org.apache.commons.collections4.CollectionUtils;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletResponse;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * 订单Controller
 * 
 * @author ruoyi
 * @date 2026-03-02
 */
@RestController
@RequestMapping("/order/user")
public class OrderUserController extends BaseController
{
    @Resource
    private IOrdersService ordersService;

    @Resource
    private OrderConvert orderConvert;

    /**
     * 查询订单列表
     */
    @PreAuthorize("@ss.hasPermi('order:user:list')")
    @GetMapping("/list")
    public TableDataInfo list(Orders orders)
    {
        if (!Objects.equals(OrderStatusEnum.NEW.getCode(),orders.getStatus())){
            orders.setOrderUserId(getUserId());
        }
        startPage();
        List<Orders> list = ordersService.selectOrdersList(orders);
        if (CollectionUtils.isEmpty(list)){
            return getDataTable(list);
        }

        List<OrdersVO> resultList = list.stream().map(OrderConvert::toOrdersVO).collect(Collectors.toList());
        orderConvert.orderListFill(resultList);
        return getDataTable(resultList);
    }

    /**
     * 获取订单详细信息
     */
    @PreAuthorize("@ss.hasPermi('order:user:query')")
    @GetMapping(value = "/{id}")
    public AjaxResult getInfo(@PathVariable("id") Long id)
    {
        return success(ordersService.selectOrdersById(id));
    }

    /**
     * 接受订单
     */
    @PreAuthorize("@ss.hasPermi('order:user:edit')")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PostMapping("/confirm")
    public AjaxResult confirm(@RequestBody Orders orders)
    {
        orders.setOrderUserId(getUserId());
        return toAjax(ordersService.confirmOrders(orders));
    }

    /**
     * 完成订单
     */
    @PreAuthorize("@ss.hasPermi('order:user:edit')")
    @Log(title = "订单", businessType = BusinessType.UPDATE)
    @PostMapping("/finish")
    public AjaxResult finish(@RequestBody Orders orders)
    {
        if (orders.getId() == null){
            return AjaxResult.error("id不能为空");
        }
        Orders orderQueryResult = ordersService.selectOrdersById(orders.getId());
        if (orderQueryResult == null){
            return AjaxResult.error("订单不正确");
        }
        if (!orderQueryResult.getOrderUserId().equals(getUserId())){
            return AjaxResult.error("非本人订单");
        }
        return toAjax(ordersService.finishOrders(orders));
    }



}
