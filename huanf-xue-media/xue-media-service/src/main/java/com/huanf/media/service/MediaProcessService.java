package com.huanf.media.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.huanf.domain.entity.MediaProcess;

import java.util.List;

/**
 * (MediaProcess)表服务接口
 *
 * @author makejava
 * @since 2024-04-15 22:18:38
 */
public interface MediaProcessService extends IService<MediaProcess> {
    /**
     * @description 获取待处理任务
     * @param shardIndex 分片序号
     * @param shardTotal 分片总数
     * @param count 获取记录数
     */
    List<MediaProcess> getMediaProcessList(int shardIndex, int shardTotal, int count);

    /**
     *  开启一个任务
     * @param id 任务id
     * @return true开启任务成功，false开启任务失败
     */
    boolean startTask(long id);

    /**
     * @description 保存任务结果
     * @param taskId  任务id
     * @param status 任务状态
     * @param fileId  文件id
     * @param url url
     * @param errorMsg 错误信息
     * @return void
     * @author Mr.M
     * @date 2022/10/15 11:29
     */
    void saveProcessFinishStatus(Long taskId,String status,String fileId,String url,String errorMsg);

}