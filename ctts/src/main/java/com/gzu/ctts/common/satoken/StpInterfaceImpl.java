package com.gzu.ctts.common.satoken;

import cn.dev33.satoken.stp.StpInterface;
import com.gzu.ctts.entity.Role;
import com.gzu.ctts.entity.User;
import com.gzu.ctts.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
@RequiredArgsConstructor
public class StpInterfaceImpl implements StpInterface {

    private final UserService userService;

    @Override
    public List<String> getPermissionList(Object o, String s) {
        List<String> permissionList = new ArrayList<>();
        permissionList.add("TASK_READ");
        return permissionList;
    }

    @Override
    public List<String> getRoleList(Object o, String s) {

        User user = userService.getUserById(Long.parseLong(o.toString()));
        if (user != null && user.getRoles() != null && !user.getRoles().isEmpty()) {
            return user.getRoles().stream().map(Role::getRoleCode).toList();
        }
        return List.of();
    }
}
