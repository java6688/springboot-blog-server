package com.microopenai.blog.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.microopenai.blog.entity.Quotation;
import com.microopenai.blog.entity.Quotation;
import com.microopenai.blog.handler.DatabseException;
import com.microopenai.blog.mapper.QuotationMapper;
import com.microopenai.blog.middleware.ResponseResult;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@RestController
@Api(tags = "收藏语录管理")
public class QuotationController extends BasicController {
    @Autowired
    private QuotationMapper mapper;

    @GetMapping("/quotation/list")
    @ApiOperation("获取收藏语录列表")
    public ResponseResult<Page<Quotation>> getList(int index, int size) {
        Page<Quotation> quotationPage = new Page<>(index, size);
        Page<Quotation> list = mapper.selectPage(quotationPage, null);
        return new ResponseResult<>(list);
    }
    @PostMapping("/quotation")
    @ApiOperation("添加收藏语录")
    public ResponseResult<Quotation> add(@RequestBody Quotation quotation) {
        LocalDate currentTime = LocalDate.now();
        quotation.setCreateTime(currentTime);
        LocalDate publishTime = quotation.getPublishTime();
        if(publishTime == null) {
            quotation.setPublishTime(currentTime);
        }
        int i = mapper.insert(quotation);
        if(i > 0) {
            return new ResponseResult("插入数据成功", quotation);
        }
        throw new DatabseException("插入数据失败");
    }
    @PutMapping("/quotation")
    @ApiOperation("编辑收藏语录")
    public ResponseResult<Quotation> edit(@RequestBody Quotation quotation) {
        int i = mapper.updateById(quotation);
        if(i > 0) {
            return new ResponseResult("更新数据成功", quotation);
        }
        throw new DatabseException("更新数据失败");
    }
    @DeleteMapping("/quotation/{id}")
    @ApiOperation("删除收藏语录")
    public ResponseResult<Quotation> del(@PathVariable int id) {
        int i = mapper.deleteById(id);
        if(i > 0) {
            return new ResponseResult("删除成功");
        }
        throw new DatabseException("删除失败");
    }
}
