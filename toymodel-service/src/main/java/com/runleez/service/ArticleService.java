package com.runleez.service;

import com.runleez.api.model.vo.article.dto.ArticleDTO;
import com.runleez.repository.entity.ArticleDO;

import java.util.List;

public interface ArticleService {
    List<ArticleDTO> listAllArticles();
    String queryAuthorById(int id);
    
    boolean saveArticle(ArticleDO articleDO);
}
