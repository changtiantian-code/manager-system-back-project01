package org.example.filter;

public class CurrentHolder {
    private static final ThreadLocal<Integer> CURRENT_ID = new ThreadLocal<>();

    /**
     * 设置当前用户ID
     * @param id 用户ID
     */
    public static void setCurrentId(Integer id) {
        CURRENT_ID.set(id);
    }

    /**
     * 获取当前用户ID
     * @return 用户ID
     */
    public static Integer getCurrentId() {
        return CURRENT_ID.get();
    }

    /**
     * 移除当前用户ID
     */
    public static void remove() {
        CURRENT_ID.remove();
    }
}
