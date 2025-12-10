package com.runleez.repository.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.runleez.repository.entity.ArticleDO;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface ArticleMapper extends BaseMapper<ArticleDO> {
}
