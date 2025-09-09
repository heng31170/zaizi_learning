package com.huanf.domain.dto;

import com.huanf.domain.entity.CourseTeacher;
import lombok.Data;

import java.util.List;

/**
 * @author: 35238
 * 功能: 课程预览
 * 时间: 2024-05-22 21:58
 */
@Data
public class CoursePreviewDto {

    //课程基本信息,课程营销信息
    CourseBaseInfoDto courseBase;

    //课程计划信息
    List<TeachplanDto> teachplans;

    //任课老师
    List<CourseTeacher> teachers;
}