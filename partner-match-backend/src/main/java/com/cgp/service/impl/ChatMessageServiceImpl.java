package com.cgp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.cgp.mapper.ChatMessageMapper;
import com.cgp.model.domain.ChatMessage;
import com.cgp.service.ChatMessageService;
import org.springframework.stereotype.Service;

/**
* @author cgp
*/
@Service
public class ChatMessageServiceImpl extends ServiceImpl<ChatMessageMapper, ChatMessage>
    implements ChatMessageService {

}




