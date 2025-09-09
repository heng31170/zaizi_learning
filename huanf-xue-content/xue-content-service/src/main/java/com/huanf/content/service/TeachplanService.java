package com.huanf.content.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.huanf.domain.dto.BindTeachplanMediaDto;
import com.huanf.domain.dto.SaveTeachplanDto;
import com.huanf.domain.dto.TeachplanDto;
import com.huanf.domain.entity.Teachplan;
import com.huanf.domain.entity.TeachplanMedia;

import java.util.List;

/**
 * 课程计划(Teachplan)表服务接口
 *
 * @author makejava
 * @since 2024-04-07 20:46:48
 */
public interface TeachplanService extends IService<Teachplan> {

    /**
     * 根据课程id查询课程计划
     * @param courseId 课程计划
     * @return
     */
    List<TeachplanDto> findTeachplanTree(Long courseId);

    /**
     * 课程计划的新增|修改
     * @param saveTeachplanDto
     */
    void saveTeachplan(SaveTeachplanDto saveTeachplanDto);

    /**
     * 删除课程计划
     * @param teachplanId 课程计划id
     */
    void deleteTeachplan(Long teachplanId);

    /**
     * 课程计划层级 下移
     * @param teachplanId 课程计划id
     */
    void movedownTeachplan(Long teachplanId);

    /**
     * 课程计划层级 上移
     * @param teachplanId 课程计划id
     */
    void moveupTeachplan(Long teachplanId);

    /**
     * @description 教学计划绑定媒资
     * @param bindTeachplanMediaDto
     * @return com.xuecheng.content.model.po.TeachplanMedia
     * @author Mr.M
     * @date 2022/9/14 22:20
     */
    TeachplanMedia associationMedia(BindTeachplanMediaDto bindTeachplanMediaDto);

}