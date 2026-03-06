package com.crawler;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;

import java.io.IOException;

/**
 * HUMAN 3.0 挑战项目：我的第一个 Java 爬虫
 * 目标：从 Hacker News 获取最新的科技新闻标题
 */
public class Main {
    public static void main(String[] args) {
        // 1. 设定目标 URL
        String url = "https://news.ycombinator.com/";

        System.out.println("🚀 正在启动爬虫...");
        System.out.println("🎯 目标: " + url);

        try {
            // 2. 连接并获取 HTML 文档
            // .userAgent(...) 是为了伪装成浏览器，防止被某些简单反爬虫机制拦截
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/91.0.4472.124 Safari/537.36")
                    .timeout(5000) // 5秒超时
                    .get();

            System.out.println("✅ 连接成功！开始解析数据...\n");

            // 3. 选择页面上的元素
            // 在 Hacker News 上，新闻标题包含在 class=\"titleline\" 的 span 标签中
            Elements newsHeadlines = doc.select(".titleline > a");

            // 4. 遍历并打印结果
            int count = 1;
            for (Element headline : newsHeadlines) {
                String title = headline.text();
                String link = headline.attr("href");

                System.out.println(count + ". " + title);
                System.out.println("   🔗 " + link);
                System.out.println("   ------------------------------------------------");
                
                count++;
                
                // 为了演示，只打印前 10 条
                if (count > 10) break; 
            }

            System.out.println("\n🎉 任务完成！你刚刚从互联网'掠夺'了数据！");

        } catch (IOException e) {
            System.err.println("❌ 发生错误: " + e.getMessage());
            System.err.println("💡 提示: 请检查你的网络连接，或者该网站可能暂时无法访问。");
        }
    }
}
