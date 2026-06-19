package com.cgp.controller;


import com.cgp.common.BaseResponse;
import com.cgp.common.ErrorCode;
import com.cgp.common.ResultUtils;
import com.cgp.exception.BusinessException;
import com.cgp.model.domain.Team;
import com.cgp.model.domain.User;
import com.cgp.model.dto.TeamQuery;
import com.cgp.model.request.*;
import com.cgp.model.vo.TeamUserVO;
import com.cgp.service.TeamService;
import com.cgp.service.UserService;
import org.springframework.beans.BeanUtils;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;

/**
 * 队伍接口
 *
 * @author zyf
 */
@RestController
@RequestMapping("/team")
public class TeamController {
    /**
     * 用户服务
     */
    @Resource
    private UserService userService;

    /**
     * 队伍服务
     */
    @Resource
    private TeamService teamService;

    /**
     * 创建队伍接口
     *
     * @param teamAddRequest 队伍信息
     * @param request
     * @return 队伍id
     */
    @PostMapping("/add")
    public BaseResponse<Long> addTeam(@RequestBody TeamAddRequest teamAddRequest, HttpServletRequest request) {
        if (teamAddRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        Team team = new Team();
        BeanUtils.copyProperties(teamAddRequest, team);
        User loginUser = userService.getLoginUser(request);
        long teamId = teamService.addTeam(team, loginUser);
        return ResultUtils.success(teamId);
    }

    /**
     * 更新队伍接口
     *
     * @param teamUpdateRequest 新的队伍信息
     * @param request
     * @return 是否更新成功
     */
    @PostMapping("/update")
    public BaseResponse<Boolean> updateTeam(@RequestBody TeamUpdateRequest teamUpdateRequest, HttpServletRequest request) {
        if (teamUpdateRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User loginUser = userService.getLoginUser(request);
        boolean result = teamService.updateTeam(teamUpdateRequest, loginUser);
        if (!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "修改队伍失败");
        }
        return ResultUtils.success(true);
    }

    /**
     * 查询队伍接口
     *
     * @param teamQuery 查询信息
     * @return 匹配的队伍
     */
    @GetMapping("/list")
    public BaseResponse<List<TeamUserVO>> listTeams(TeamQuery teamQuery) {
        if (teamQuery == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        teamQuery.setPageNum(null);
        teamQuery.setPageSize(null);
        List<TeamUserVO> teamUserVOList = teamService.listTeams(teamQuery);
        return ResultUtils.success(teamUserVOList);
    }

    /**
     * 分页查询队伍接口
     *
     * @param teamQuery 查询信息
     * @return 匹配的队伍
     */
    @GetMapping("/list/page")
    public BaseResponse<List<TeamUserVO>> listTeamsByPage(TeamQuery teamQuery) {
        if (teamQuery == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        List<TeamUserVO> teamUserVOList = teamService.listTeams(teamQuery);
        return ResultUtils.success(teamUserVOList);
    }

    /**
     * 根据 id 查询队伍
     *
     * @param teamId 队伍 id
     * @return 队伍信息
     */
    @GetMapping("/get")
    public BaseResponse<TeamUserVO> getTeamById(Long teamId) {
        if (teamId == null || teamId <= 0) {
            throw new BusinessException(ErrorCode.NULL_ERROR, "队伍不存在");
        }
        TeamUserVO teamUserVO = teamService.getTeamById(teamId);
        return ResultUtils.success(teamUserVO);
    }

    /**
     * 加入队伍接口
     *
     * @param teamJoinRequest 队伍信息
     * @return 是否加入成功
     */
    @PostMapping("/join")
    public BaseResponse<Boolean> joinTeam(@RequestBody TeamJoinRequest teamJoinRequest, HttpServletRequest request) {
        if (teamJoinRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User loginUser = userService.getLoginUser(request);
        boolean result = teamService.joinTeam(teamJoinRequest, loginUser);
        if (!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "加入队伍失败");
        }
        return ResultUtils.success(true);
    }

    /**
     *  退出队伍接口
     * @param teamQuitRequest 队伍信息
     * @param request
     * @return 是否退出成功
     */
    @PostMapping("/quit")
    public BaseResponse<Boolean> quitTeam(@RequestBody TeamQuitRequest teamQuitRequest, HttpServletRequest request) {
        if (teamQuitRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User loginUser = userService.getLoginUser(request);
        boolean result = teamService.quitTeam(teamQuitRequest, loginUser);
        if (!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "退出队伍失败");
        }
        return ResultUtils.success(true);
    }

    /**
     * 删除（解散）队伍接口
     *
     * @param teamDeleteRequest 队伍信息
     * @param request
     * @return 是否删除成功
     */
    @PostMapping("/delete")
    public BaseResponse<Boolean> deleteTeam(@RequestBody TeamDeleteRequest teamDeleteRequest, HttpServletRequest request) {
        if (teamDeleteRequest == null) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User loginUser = userService.getLoginUser(request);
        boolean result = teamService.deleteTeam(teamDeleteRequest, loginUser);
        if (!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "删除队伍失败");
        }
        return ResultUtils.success(true);
    }

    /**
     * 更换队伍头像接口
     *
     * @param avatarFile 头像文件
     * @param teamId 队伍 id
     * @param request
     * @return 是否更换成功
     */
    @PostMapping("/avatar")
    public BaseResponse<Boolean> updateTeamAvatar(@RequestParam("avatarFile") MultipartFile avatarFile, @RequestParam("teamId") Long teamId, HttpServletRequest request) {
        if (avatarFile == null || teamId == null || teamId <= 0) {
            throw new BusinessException(ErrorCode.PARAMS_ERROR);
        }
        User loginUser = userService.getLoginUser(request);
        if (loginUser == null) {
            throw new BusinessException(ErrorCode.NOT_LOGIN);
        }
        Boolean result = teamService.updateTeamAvatar(avatarFile, loginUser, teamId);
        if (!result) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "更换头像失败");
        }
        return ResultUtils.success(true);
    }
}

