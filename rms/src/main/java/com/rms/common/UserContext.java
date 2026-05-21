package com.rms.common;

/**
 * 用户上下文 - 用于存储当前登录用户信息
 * 使用ThreadLocal实现线程隔离
 *
 * @author RMS
 */
public class UserContext {
    
    private static final ThreadLocal<Long> CURRENT_USER_ID = new ThreadLocal<>();
    
    private static final ThreadLocal<String> CURRENT_USERNAME = new ThreadLocal<>();
    
    private static final ThreadLocal<Integer> CURRENT_ROLE = new ThreadLocal<>();

    /**
     * 设置当前用户ID
     */
    public static void setCurrentUserId(Long userId) {
        CURRENT_USER_ID.set(userId);
    }

    /**
     * 获取当前用户ID
     */
    public static Long getCurrentUserId() {
        return CURRENT_USER_ID.get();
    }

    /**
     * 设置当前用户名
     */
    public static void setCurrentUsername(String username) {
        CURRENT_USERNAME.set(username);
    }

    /**
     * 获取当前用户名
     */
    public static String getCurrentUsername() {
        return CURRENT_USERNAME.get();
    }

    /**
     * 设置当前用户角色
     */
    public static void setCurrentRole(Integer role) {
        CURRENT_ROLE.set(role);
    }

    /**
     * 获取当前用户角色
     */
    public static Integer getCurrentRole() {
        return CURRENT_ROLE.get();
    }

    /**
     * 清除当前用户信息(防止内存泄漏)
     */
    public static void clear() {
        CURRENT_USER_ID.remove();
        CURRENT_USERNAME.remove();
        CURRENT_ROLE.remove();
    }
}
