package com.runleez.controller;

import com.runleez.api.model.vo.article.dto.ArticleDTO;
import com.runleez.config.ImageProperties;
import com.runleez.repository.entity.ArticleDO;
import com.runleez.service.ArticleService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import java.io.File;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;
import java.util.List;
import java.util.Random;

@RestController
@CrossOrigin(origins = "*")
public class ArticleRestController {
    @Resource
    private ArticleService articleService;
    @Autowired
    private ImageProperties imageProperties;
    
    
    /**
     * 获取首页文章列表
     */
    @RequestMapping("articles")
    public List<ArticleDTO> getHomeArticleList(){
        List<ArticleDTO> list = articleService.listAllArticles();
        for (ArticleDTO articleDTO : list) {
            System.out.println(articleDTO);
        }
        return list;
    }

    /**
     * 保存前端提交的文章
     */
    @PostMapping("post")
//    @PostMapping(value = "post", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public boolean post(@RequestParam("title") String title, @RequestParam("summary") String summary, @RequestParam("image") MultipartFile image) {
        System.out.println(image.getOriginalFilename());
        ArticleDO articleDO = new ArticleDO();
        articleDO.setTitle(title);
        articleDO.setSummary(summary);
        String imgUrl = imageProperties.buildImgUrl(genTmpFileName()) + ".png";
//        String imgUrl = imageProperties.buildImgUrl(image.getOriginalFilename());
        System.out.println(imgUrl);
        articleDO.setPicture(imgUrl);
        
        try {
            //通过transferTo()方法将图片数据写入到磁盘中（推荐，更高效），也可以手动通过文件流等方式写
            File destFile = new File(imgUrl);
            File parentFile = destFile.getParentFile();
            if(!parentFile.exists()) {
                parentFile.mkdirs();
            }
            image.transferTo(destFile);
        } catch (IOException e) {
            e.printStackTrace();
        }
        
        boolean res = articleService.saveArticle(articleDO);
        System.out.println("保存文章：" + res);
        return res;
    }


    /**
     * 生成文件临时名称
     */
    private String genTmpFileName(){
        Random random = new Random();
//        原文链接：https://blog.csdn.net/qq_34523427/article/details/141392110
        DateTimeFormatterBuilder builder = new DateTimeFormatterBuilder().appendPattern("yyyyMMddHHmmss");
        builder.appendValue(ChronoField.MILLI_OF_SECOND, 3);
        DateTimeFormatter dtf = builder.toFormatter();
        return LocalDateTime.now().format(dtf) + "_" + random.nextInt(100);
        
//        return LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + "_" + random.nextInt(100);
    }
}
