package com.huanf.content.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.huanf.domain.entity.CoursePublish;
import org.apache.ibatis.annotations.Mapper;

/**
 * 课程发布(CoursePublish)表数据库访问层
 *
 * @author makejava
 * @since 2024-05-26 22:14:40
 */
@Mapper
public interface CoursePublishMapper extends BaseMapper<CoursePublish> {

}