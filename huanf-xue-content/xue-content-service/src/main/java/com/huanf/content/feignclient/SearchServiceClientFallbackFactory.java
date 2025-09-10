package com.huanf.content.feignclient;

import com.huanf.po.CourseIndex;
import feign.hystrix.FallbackFactory;
import org.springframework.stereotype.Component;

/**
 * @author: 35238
 * 功能: 当feign调用异常的时候，也就是SearchServiceClient接口异常的时候，就会走这个SearchServiceClientFallbackFactory类
 * 时间: 2024-06-07 22:14
 */
@Component
public class SearchServiceClientFallbackFactory implements FallbackFactory<SearchServiceClient> {
    @Override
    public SearchServiceClient create(Throwable throwable) {
        return new SearchServiceClient() {
            @Override
            public Boolean add(CourseIndex courseIndex) {
                System.err.println("xue-content-service模块在远程调用xue-media-api模块时无响应或发生异常，已熔断，相关堆栈信息: "+throwable.toString());
                return false;
            }
        };
    }
}