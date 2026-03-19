package com.ruoyi.system.service.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ruoyi.system.mapper.ServiceItemMapper;
import com.ruoyi.system.domain.ServiceItem;
import com.ruoyi.system.service.IServiceItemService;

/**
 * 服务项目Service业务层处理
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
@Service
public class ServiceItemServiceImpl implements IServiceItemService 
{
    @Autowired
    private ServiceItemMapper serviceItemMapper;

    /**
     * 查询服务项目
     * 
     * @param id 服务项目主键
     * @return 服务项目
     */
    @Override
    public ServiceItem selectServiceItemById(Long id)
    {
        return serviceItemMapper.selectServiceItemById(id);
    }

    /**
     * 查询服务项目列表
     * 
     * @param serviceItem 服务项目
     * @return 服务项目
     */
    @Override
    public List<ServiceItem> selectServiceItemList(ServiceItem serviceItem)
    {
        return serviceItemMapper.selectServiceItemList(serviceItem);
    }

    /**
     * 新增服务项目
     * 
     * @param serviceItem 服务项目
     * @return 结果
     */
    @Override
    public int insertServiceItem(ServiceItem serviceItem)
    {
        return serviceItemMapper.insertServiceItem(serviceItem);
    }

    /**
     * 修改服务项目
     * 
     * @param serviceItem 服务项目
     * @return 结果
     */
    @Override
    public int updateServiceItem(ServiceItem serviceItem)
    {
        return serviceItemMapper.updateServiceItem(serviceItem);
    }

    /**
     * 批量删除服务项目
     * 
     * @param ids 需要删除的服务项目主键
     * @return 结果
     */
    @Override
    public int deleteServiceItemByIds(Long[] ids)
    {
        return serviceItemMapper.deleteServiceItemByIds(ids);
    }

    /**
     * 删除服务项目信息
     * 
     * @param id 服务项目主键
     * @return 结果
     */
    @Override
    public int deleteServiceItemById(Long id)
    {
        return serviceItemMapper.deleteServiceItemById(id);
    }

    @Override
    public List<ServiceItem> selectServiceItemByIdList(List<Long> serviceItemIds) {
        return serviceItemMapper.selectServiceItemByIdList(serviceItemIds);
    }
}
