package com.huanf.media.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.huanf.base.model.PageParams;
import com.huanf.base.model.PageResult;
import com.huanf.base.model.RestResponse;
import com.huanf.domain.dto.QueryMediaParamsDto;
import com.huanf.domain.dto.UploadFileParamsDto;
import com.huanf.domain.dto.UploadFileResultDto;
import com.huanf.domain.entity.MediaFiles;

import java.io.File;

/**
 * 媒资信息(MediaFiles)表服务接口
 *
 * @author makejava
 * @since 2024-04-15 22:18:03
 */
public interface MediaFilesService extends IService<MediaFiles> {

    //根据媒资id查询文件信息
    MediaFiles getFileById(String mediaId);

    /**
     * @description 媒资文件查询方法
     * @param pageParams 分页参数
     * @param queryMediaParamsDto 查询条件
     * @return com.xuecheng.base.model.PageResult<com.xuecheng.media.model.po.MediaFiles>
     */
    PageResult<MediaFiles> queryMediaFiels(Long companyId, PageParams pageParams, QueryMediaParamsDto queryMediaParamsDto);

    /**
     * 上传图片文件
     * @param companyId 机构id
     * @param uploadFileParamsDto 上传文件信息
     * @param localFilePath 文件磁盘路径
     * @param objectName 自定义文件磁盘路径，可不传
     * @return 文件信息
     */
    UploadFileResultDto uploadFile(Long companyId, UploadFileParamsDto uploadFileParamsDto, String localFilePath, String objectName);

    /**
     * 为了让事务不失效，把MediaFilesServiceImpl的addMediaFilesToDb方法写一份到这个接口
     * @param companyId
     * @param fileMd5
     * @param uploadFileParamsDto
     * @param bucket
     * @param objectName
     * @return
     */
    MediaFiles addMediaFilesToDb(Long companyId, String fileMd5, UploadFileParamsDto uploadFileParamsDto, String bucket, String objectName);

    /**
     * @description 上传视频-检查文件是否存在
     * @param fileMd5 文件的md5
     */
    RestResponse<Boolean> checkFile(String fileMd5);

    /**
     * @description 上传视频-检查分块是否存在
     * @param fileMd5  文件的md5
     * @param chunkIndex  分块序号
     */
    RestResponse<Boolean> checkChunk(String fileMd5, int chunkIndex);

    /**
     * @description 上传视频-上传分块
     * @param fileMd5  文件md5
     * @param chunk  分块序号
     * @param localChunkFilePath  分块文件本地路径
     */
    RestResponse uploadChunk(String fileMd5,int chunk,String localChunkFilePath);


    /**
     * @description 上传视频-合并分块
     * @param companyId  机构id
     * @param fileMd5  文件md5
     * @param chunkTotal 分块总和
     * @param uploadFileParamsDto 文件信息
     */
    RestResponse mergechunks(Long companyId, String fileMd5, int chunkTotal, UploadFileParamsDto uploadFileParamsDto);

    /**
     * 从minio下载文件
     * @param bucket 桶
     * @param objectName 对象名称
     * @return 下载后的文件
     */
    File downloadFileFromMinIO(String bucket, String objectName);

    /**
     * 将文件上传到minio
     * @param localFilePath 文件本地路径
     * @param mimeType 媒体类型
     * @param bucket 桶
     * @param objectName 对象名
     * @return
     */
    boolean addMediaFilesToMinIO(String localFilePath,String mimeType,String bucket, String objectName);
}