package com.microopenai.blog.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.microopenai.blog.entity.Quotation;
import org.apache.ibatis.annotations.Mapper;

@Mapper
public interface QuotationMapper extends BaseMapper<Quotation> {

}
