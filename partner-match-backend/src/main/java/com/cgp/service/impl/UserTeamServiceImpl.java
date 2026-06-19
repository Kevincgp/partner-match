package com.cgp.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;

import com.cgp.mapper.UserTeamMapper;
import com.cgp.model.domain.UserTeam;
import com.cgp.service.UserTeamService;
import org.springframework.stereotype.Service;

/**
 * 用户队伍关系服务
 *
* @author cgp
*/
@Service
public class UserTeamServiceImpl extends ServiceImpl<UserTeamMapper, UserTeam>
    implements UserTeamService {

}




