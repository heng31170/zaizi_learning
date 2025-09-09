package com.huanf.service;

import com.huanf.domain.MqMessage;
import lombok.Data;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.*;

/**
 * @author: 35238
 * 功能:
 * 时间: 2024-05-27 21:37
 */
@Data
public abstract class MessageProcessAbstract {

    @Autowired
    MqMessageService mqMessageService;

    /**
     * @param mqMessage 执行任务内容
     * @return boolean true:处理成功，false处理失败
     * @description 任务处理
     * @author Mr.M
     * @date 2022/9/21 19:47
     */
    public abstract boolean execute(MqMessage mqMessage);


    /**
     * @description 扫描消息表多线程执行任务
     * @param shardIndex 分片序号
     * @param shardTotal 分片总数
     * @param messageType  消息类型
     * @param count  一次取出任务总数
     * @param timeout 预估任务执行时间,到此时间如果任务还没有结束则强制结束 单位秒
     * @return void
     * @author Mr.M
     * @date 2022/9/21 20:35
     */
    public void process(int shardIndex, int shardTotal,  String messageType,int count,long timeout) {

        try {
            //扫描消息表获取任务清单
            List<MqMessage> messageList = mqMessageService.getMessageList(shardIndex, shardTotal,messageType, count);
            //任务个数
            int size = messageList.size();
            System.out.println("取出待处理消息"+size+"条");
            if(size<=0){
                shardTotal = 1;
                messageList = mqMessageService.getMessageList(shardIndex, shardTotal,messageType, count);
                //任务个数
                size = messageList.size();
                System.out.println("细粒度-取出待处理消息"+size+"条");
                if(size<=0){
                    return ;
                }
            }

            //创建线程池
            ExecutorService threadPool = Executors.newFixedThreadPool(size);
            //计数器
            CountDownLatch countDownLatch = new CountDownLatch(size);
            messageList.forEach(message -> {
                threadPool.execute(() -> {
                    System.out.println("开始任务: " + message);
                    //处理任务
                    try {
                        boolean result = execute(message);
                        if(result){
                            System.out.println("任务执行成功: " + message);
                            //更新任务状态,删除消息表记录,添加到历史表
                            int completed = mqMessageService.completed(message.getId());
                            if (completed>0){
                                System.out.println("任务执行成功: " + message);
                            }else{
                                System.out.println("任务执行失败: " + message);
                            }
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                    }finally {
                        //计数
                        countDownLatch.countDown();
                    }
                    System.out.println("结束任务: " + message);

                });
            });

            //等待,给一个充裕的超时时间,防止无限等待，到达超时时间还没有处理完成则结束任务
            countDownLatch.await(timeout,TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();

        }

    }

}