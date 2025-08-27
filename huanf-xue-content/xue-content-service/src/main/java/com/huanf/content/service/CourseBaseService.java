package com.huanf.content.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.huanf.base.model.PageParams;
import com.huanf.base.model.PageResult;
import com.huanf.domain.dto.AddCourseDto;
import com.huanf.domain.dto.CourseBaseInfoDto;
import com.huanf.domain.dto.QueryCourseParamsDto;
import com.huanf.domain.entity.CourseBase;
import org.springframework.transaction.annotation.Transactional;

/**
 * 课程基本信息(CourseBase)表服务接口
 *
 * @author makejava
 * @since 2024-03-30 22:33:49
 */
public interface CourseBaseService extends IService<CourseBase> {

    /**
     * 分页查询
     * @param pageParams 分页参数
     * @param dto 查询条件
     */
    PageResult<CourseBase> queryCourseBaseList(PageParams pageParams, QueryCourseParamsDto dto);

    /**
     * 课程新增
     * @param companyId
     * @param dto
     * @return
     */
    @Transactional
    CourseBaseInfoDto createCourseBase(Long companyId, AddCourseDto dto);

}