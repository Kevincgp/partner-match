package com.cgp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.cgp.mapper.TagMapper;
import com.cgp.model.domain.Tag;
import com.cgp.service.TagService;
import org.springframework.stereotype.Service;

/**
 * 标签服务
 *
* @author cgp
*/
@Service
public class TagServiceImpl extends ServiceImpl<TagMapper, Tag>
    implements TagService {

}




