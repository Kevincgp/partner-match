package com.cgp.controller;


import com.cgp.common.BaseResponse;
import com.cgp.common.ResultUtils;
import com.cgp.model.domain.Tag;
import com.cgp.service.TagService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * 标签接口
 *
 * @author cgp
 */
@RestController
@RequestMapping("/tag")
public class TagController {
    /**
     * 标签服务
     */
    @Resource
    private TagService tagService;

    @GetMapping("/get")
    public BaseResponse<List<Tag>> getAllTags() {
        List<Tag> tagList = tagService.list();
        return ResultUtils.success(tagList);
    }
}
