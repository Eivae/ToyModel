package com.runleez.service.Impl;

import com.runleez.api.model.vo.article.dto.ArticleDTO;
import com.runleez.repository.dao.ArticleDAO;
import com.runleez.repository.entity.ArticleDO;
import com.runleez.service.ArticleService;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.ArrayList;
import java.util.List;

@Service
public class ArticleServiceImpl implements ArticleService {
    @Resource
    private ArticleDAO articleDAO;

    @Override
    public List<ArticleDTO> listAllArticles() {
        List<ArticleDO> articleDOList = articleDAO.queryAllArticles();
        List<ArticleDTO> articleDTOList = new ArrayList<>(articleDOList.size());
        for (ArticleDO articleDO : articleDOList) {
            ArticleDTO articleDTOTmp = new ArticleDTO();
            articleDTOTmp.setTitle(articleDO.getTitle());
            articleDTOTmp.setSummary(articleDO.getSummary());
            articleDTOTmp.setPicture(articleDO.getPicture());
            articleDTOTmp.setCreateTime(articleDO.getCreateTime());
            
        }
        return null;
//        List<ArticleDTO> dtoList = new ArrayList<>();
//        List<ArticleDO> doList = articleDAO.queryAllArticles();
//        for(ArticleDO articleDO: doList) {
//            ArticleDTO articleDTO = new ArticleDTO();
//            articleDTO.setCreateTime(articleDO.getCreateTime().getTime());
//            articleDTO.setUpdateTime(articleDO.getUpdateTime().getTime());
//            articleDTO.setPictureUrl("");
//            if (!articleDO.getPicture().isEmpty()) {
//                articleDTO.setPictureUrl("file:///" + articleDO.getPicture());
//            }
//            dtoList.add(articleDTO);
//        }
//        return dtoList;
    }

    @Override
    public String queryAuthorById(int id) {
//        这是dev01的修改
        return null;
    }

    
    
    @Override
    public boolean saveArticle(ArticleDO articleDO) {
        return articleDAO.saveOrUpdate(articleDO);
    }
}
