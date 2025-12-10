package com.runleez.repository.dao;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.runleez.api.model.vo.article.dto.ArticleDTO;
import com.runleez.repository.entity.ArticleDO;
import com.runleez.repository.mapper.ArticleMapper;
import org.springframework.stereotype.Repository;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ArticleDAO extends ServiceImpl<ArticleMapper, ArticleDO> {
    @Resource
    private ArticleMapper articleMapper;
    
    public List<ArticleDO> queryAllArticles() {
        return articleMapper.selectList(null);
    } 
    
    public boolean saveOrUpdate(ArticleDO articleDO) {
        return articleMapper.insert(articleDO) == 1;
    }
}
