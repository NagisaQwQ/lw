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
 * 服务项目对象 service_item
 * 
 * @author ruoyi
 * @date 2026-03-09
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ServiceItem extends BaseEntity
{
    private static final long serialVersionUID = 1L;

    private Long id;

    /** 服务项目名称 */
    @Excel(name = "服务项目名称")
    private String title;

    /** 服务项目内容 */
    @Excel(name = "服务项目内容")
    private String detail;

    /** 扩展信息 */
    @Excel(name = "扩展信息")
    private String feature;

    /** 创建时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "创建时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date gmtCreate;

    /** 修改时间 */
    @JsonFormat(pattern = "yyyy-MM-dd")
    @Excel(name = "修改时间", width = 30, dateFormat = "yyyy-MM-dd")
    private Date gmtModify;

    /** 删除标记 */
    @Excel(name = "删除标记")
    private String deleted;

}
