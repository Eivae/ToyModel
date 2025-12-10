package com.runleez.api.model.vo.article.dto;

import lombok.Data;
import java.io.Serializable;
import java.util.Date;

@Data
public class ArticleDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    /**
     * 作者id
     */
    private int authorName;

    /**
     * 文章标题
     */
    private String title;

    /**
     * 文章摘要
     */
    private String summary;

    /**
     * 文章头图url
     */
    private String picture;

    /**
     * 文章创建事件
     */
    private Date createTime;

    /**
     * 文章修改时间
     */
    private Date updateTime;
}
