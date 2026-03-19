package com.ruoyi.system.mapper;

import java.util.List;
import com.ruoyi.system.domain.ServiceItem;
import org.apache.ibatis.annotations.Param;

/**
 * 服务项目Mapper接口
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
public interface ServiceItemMapper 
{
    /**
     * 查询服务项目
     * 
     * @param id 服务项目主键
     * @return 服务项目
     */
    public ServiceItem selectServiceItemById(Long id);

    /**
     * 查询服务项目列表
     * 
     * @param serviceItem 服务项目
     * @return 服务项目集合
     */
    public List<ServiceItem> selectServiceItemList(ServiceItem serviceItem);

    /**
     * 新增服务项目
     * 
     * @param serviceItem 服务项目
     * @return 结果
     */
    public int insertServiceItem(ServiceItem serviceItem);

    /**
     * 修改服务项目
     * 
     * @param serviceItem 服务项目
     * @return 结果
     */
    public int updateServiceItem(ServiceItem serviceItem);

    /**
     * 删除服务项目
     * 
     * @param id 服务项目主键
     * @return 结果
     */
    public int deleteServiceItemById(Long id);

    /**
     * 批量删除服务项目
     * 
     * @param ids 需要删除的数据主键集合
     * @return 结果
     */
    public int deleteServiceItemByIds(Long[] ids);

    /**
     * 通过用户ID批量查询服务项目
     *
     */
    public List<ServiceItem> selectServiceItemByIdList(@Param("serviceItemIds") List<Long> serviceItemIds);
}
