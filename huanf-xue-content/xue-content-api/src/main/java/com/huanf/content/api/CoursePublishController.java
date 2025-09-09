package com.huanf.content.api;

import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.huanf.base.enums.CourseEnum;
import com.huanf.base.enums.SystemExceptionEnum;
import com.huanf.base.exception.SystemException;
import com.huanf.base.model.RestResponse;
import com.huanf.content.service.CourseBaseService;
import com.huanf.content.service.CoursePublishPreService;
import com.huanf.content.service.CoursePublishService;
import com.huanf.content.service.CourseTeacherService;
import com.huanf.domain.dto.CoursePreviewDto;
import com.huanf.domain.entity.CourseBase;
import com.huanf.domain.entity.CoursePublishPre;
import com.huanf.domain.entity.CourseTeacher;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import java.util.Date;
import java.util.List;

/**
 * @author: 35238
 * 功能: 课程预览、课程提交审核、课程发布
 * 时间: 2024-05-22 21:12
 */
@Controller
public class CoursePublishController {

    @Autowired
    CoursePublishService coursePublishService;

    @Autowired
    CourseTeacherService courseTeacherService;

    @Autowired
    CourseBaseService courseBaseService;

    @Autowired
    CoursePublishPreService coursePublishPreService;

    //----------------------------------课程预览----------------------------------------

    @GetMapping("/coursepreview/{courseId}")
    public ModelAndView preview(@PathVariable("courseId") Long courseId){

        //获取课程预览信息
        CoursePreviewDto coursePreviewInfo = coursePublishService.getCoursePreviewInfo(courseId);

        //获取任课老师
        LambdaQueryWrapper<CourseTeacher> wrapper = new LambdaQueryWrapper<>();
        wrapper.eq(CourseTeacher::getCourseId,courseId);
        List<CourseTeacher> teacherList = courseTeacherService.list(wrapper);
        if (teacherList!=null) {
            coursePreviewInfo.setTeachers(teacherList);
        }

        ModelAndView modelAndView = new ModelAndView();
        modelAndView.addObject("model",coursePreviewInfo);
        modelAndView.setViewName("course_template");
        return modelAndView;
    }

    //---------------------------------课程提交审核--------------------------------------

    @ResponseBody
    @PostMapping ("/courseaudit/commit/{courseId}")
    public void commitAudit(@PathVariable("courseId") Long courseId){
        Long companyId = 1232141425L;
        coursePublishService.commitAudit(companyId,courseId);
    }

    //----------------------------------课程发布----------------------------------------

    @ResponseBody
    @PostMapping ("/coursepublish/{courseId}")
    public void coursepublish(@PathVariable("courseId") Long courseId){
        Long companyId = 1232141425L;
        coursePublishService.publish(companyId,courseId);

    }

    //----------------------------------审核操作----------------------------------------
    @ResponseBody
    @Transactional
    @PostMapping ("/courseaudit/commit/{courseId}/{auditCode}")
    public RestResponse<String> auditCourse(@PathVariable("courseId") Long courseId, @PathVariable("auditCode") String auditCode){
        LambdaUpdateWrapper<CourseBase> courseBaseWrapper = new LambdaUpdateWrapper<>();
        LambdaUpdateWrapper<CoursePublishPre> coursePreWrapper = new LambdaUpdateWrapper<>();
        if ("1".equals(auditCode)) {
            //更新course_base表
            courseBaseWrapper.eq(CourseBase::getId, courseId);
            courseBaseWrapper.set(CourseBase::getAuditStatus, CourseEnum.AUDIT_STATUS_YES.getCode());
            courseBaseWrapper.set(CourseBase::getChangeDate, new Date());
            boolean update1 = courseBaseService.update(courseBaseWrapper);
            if (!update1) {
                SystemException.cast(SystemExceptionEnum.PARAMS_ERROR);
            }
            //更新course_publish_pre表
            coursePreWrapper.eq(CoursePublishPre::getId, courseId);
            coursePreWrapper.set(CoursePublishPre::getStatus, CourseEnum.AUDIT_STATUS_YES.getCode());
            coursePreWrapper.set(CoursePublishPre::getAuditDate, new Date());
            boolean update2 = coursePublishPreService.update(coursePreWrapper);
            if (!update2) {
                SystemException.cast(SystemExceptionEnum.PARAMS_ERROR);
            }
            return RestResponse.success();
        }
        if ("0".equals(auditCode)) {
            //更新course_base表
            courseBaseWrapper.eq(CourseBase::getId, courseId);
            courseBaseWrapper.set(CourseBase::getAuditStatus, CourseEnum.AUDIT_STATUS_NO.getCode());
            courseBaseWrapper.set(CourseBase::getChangeDate, new Date());
            boolean update1 = courseBaseService.update(courseBaseWrapper);
            if (!update1) {
                SystemException.cast(SystemExceptionEnum.PARAMS_ERROR);
            }
            //更新course_publish_pre表
            coursePreWrapper.eq(CoursePublishPre::getId, courseId);
            coursePreWrapper.set(CoursePublishPre::getStatus, CourseEnum.AUDIT_STATUS_NO.getCode());
            coursePreWrapper.set(CoursePublishPre::getAuditDate, new Date());
            boolean update2 = coursePublishPreService.update(coursePreWrapper);
            if (!update2) {
                SystemException.cast(SystemExceptionEnum.PARAMS_ERROR);
            }
            return RestResponse.success();
        }
        return RestResponse.validfail("参数错误，请注意提交参数的格式");
    }
}