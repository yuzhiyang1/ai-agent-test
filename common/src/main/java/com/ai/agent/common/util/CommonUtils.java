package com.ai.agent.common.util;

import cn.hutool.core.util.StrUtil;

/**
 * 通用工具类
 */
public class CommonUtils {
    
    /**
     * 检查字符串是否为空
     * @param str 待检查的字符串
     * @return 如果为空返回true，否则返回false
     */
    public static boolean isEmpty(String str) {
        return StrUtil.isEmpty(str);
    }
    
    /**
     * 检查字符串是否不为空
     * @param str 待检查的字符串
     * @return 如果不为空返回true，否则返回false
     */
    public static boolean isNotEmpty(String str) {
        return StrUtil.isNotEmpty(str);
    }
    
    /**
     * 字符串格式化
     * @param template 模板字符串
     * @param params 参数
     * @return 格式化后的字符串
     */
    public static String format(String template, Object... params) {
        return StrUtil.format(template, params);
    }
}