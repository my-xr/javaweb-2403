package com.gzu.ctts.common.context;

/**
 * 当前登录用户上下文（基于 ThreadLocal）
 * 拦截器在 preHandle 中存入，Controller/Service 中取出，afterCompletion 中移除
 */
public class CurrentUserContext {

    private static final ThreadLocal<LoginUser> CURRENT_USER = new ThreadLocal<>();

    public static void set(LoginUser user) {
        CURRENT_USER.set(user);
    }

    public static LoginUser get() {
        return CURRENT_USER.get();
    }

    public static Long getUserId() {
        LoginUser u = get();
        return u == null ? null : u.getUserId();
    }

    public static String getUsername() {
        LoginUser u = get();
        return u == null ? null : u.getUsername();
    }

    public static String getRole() {
        LoginUser u = get();
        return u == null ? null : u.getRole();
    }

    public static void remove() {
        CURRENT_USER.remove();
    }

    private CurrentUserContext() {}
}
