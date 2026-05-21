package com.rms.controller;

import com.rms.common.Result;
import com.rms.dto.LoginDTO;
import com.rms.dto.RegisterDTO;
import com.rms.entity.SysUser;
import com.rms.service.SysUserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

/**
 * 认证控制器
 *
 * @author RMS
 */
@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final SysUserService userService;

    /**
     * 用户登录
     *
     * @param loginDTO 登录信息
     * @return JWT Token
     */
    @PostMapping("/login")
    public Result<String> login(@RequestBody LoginDTO loginDTO) {
        try {
            String token = userService.login(loginDTO);
            return Result.success("登录成功", token);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 用户注册
     *
     * @param registerDTO 注册信息
     * @return 用户ID
     */
    @PostMapping("/register")
    public Result<Long> register(@RequestBody RegisterDTO registerDTO) {
        try {
            Long userId = userService.register(registerDTO);
            return Result.success("注册成功", userId);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 获取当前用户信息
     *
     * @return 用户信息
     */
    @GetMapping("/info")
    public Result<SysUser> getUserInfo() {
        try {
            Long userId = com.rms.common.UserContext.getCurrentUserId();
            if (userId == null) {
                return Result.error("未登录或Token无效");
            }
            SysUser user = userService.getById(userId);
            if (user == null) {
                return Result.error("用户不存在");
            }
            // 不返回密码
            user.setPassword(null);
            return Result.success(user);
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 更新用户信息
     *
     * @param user 用户信息
     * @return 是否成功
     */
    @PutMapping("/info")
    public Result<Boolean> updateUserInfo(@RequestBody SysUser user) {
        try {
            boolean success = userService.updateById(user);
            return success ? Result.success("更新成功", true) : Result.error("更新失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }

    /**
     * 修改密码
     *
     * @param oldPassword 旧密码
     * @param newPassword 新密码
     * @return 是否成功
     */
    @PostMapping("/change-password")
    public Result<Boolean> changePassword(@RequestParam String oldPassword, 
                                          @RequestParam String newPassword) {
        try {
            Long userId = com.rms.common.UserContext.getCurrentUserId();
            boolean success = userService.changePassword(userId, oldPassword, newPassword);
            return success ? Result.success("密码修改成功", true) : Result.error("密码修改失败");
        } catch (Exception e) {
            return Result.error(e.getMessage());
        }
    }
}
