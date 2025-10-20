package cn.j3code.feigncode.support;

/**
 * @author J3
 * @package com.nchuatuo.scfeigncode.support
 * @createTime 2023/5/26 - 9:42
 * @description
 */
public interface ApiFactory {
    /**
     * 创建一个api service
     *
     * @param service Feign声明的接口类,参考包目录下所有实现类
     *                <p>
     * @param <T>
     * @param url url前缀
     * @return
     */
    <T> T create(Class<T> service, String url);
}
