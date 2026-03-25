package com.energy.platform.util;

import com.energy.platform.entity.User;
import com.energy.platform.vo.UserVO;

public class UserConvert {

    // 实体转VO，隐藏敏感信息
    public static UserVO toVO(User user) {
        UserVO vo = new UserVO();
        vo.setId(user.getId());
        vo.setUsername(user.getUsername());
        vo.setRealName(user.getRealName());
        vo.setPhone(user.getPhone());
        vo.setRole(user.getRole());
        vo.setStatus(user.getStatus());
        vo.setCreateTime(user.getCreateTime());
        return vo;
    }
}