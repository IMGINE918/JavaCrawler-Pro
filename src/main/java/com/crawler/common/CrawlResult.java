package com.crawler.common;

import lombok.Data;

/**
 * 爬虫统一抓取结果封装
 */
@Data
public class CrawlResult<T> {
    private int status;
    private String url;
    private T data;
    private String error;

    public static <T> CrawlResult<T> success(String url, T data) {
        CrawlResult<T> res = new CrawlResult<>();
        res.setStatus(200);
        res.setUrl(url);
        res.setData(data);
        return res;
    }
}
