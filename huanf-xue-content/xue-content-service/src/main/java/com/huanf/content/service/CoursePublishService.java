package com.huanf.content.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.huanf.domain.dto.CoursePreviewDto;
import com.huanf.domain.entity.CoursePublish;

/**
 * @author: 35238
 * 功能: 课程预览、课程提交审核、课程发布
 * 时间: 2024-05-22 22:01
 */
public interface CoursePublishService extends IService<CoursePublish> {

    /**
     * @description 获取课程预览信息
     * @param courseId 课程id
     */
    CoursePreviewDto getCoursePreviewInfo(Long courseId);

    /**
     * 课程提交审核
     * @param courseId  课程id
     */
    void commitAudit(Long companyId,Long courseId);

    /**
     * @description 课程发布接口
     * @param companyId 机构id
     * @param courseId 课程id
     */
    void publish(Long companyId,Long courseId);

}