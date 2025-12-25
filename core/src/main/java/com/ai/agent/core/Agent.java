package com.ai.agent.core;

/**
 * AI Agent接口定义
 */
public interface Agent {
    
    /**
     * 执行Agent的主要功能
     * @param input 输入参数
     * @return 执行结果
     */
    String execute(String input);
    
    /**
     * 获取Agent的名称
     * @return Agent名称
     */
    String getName();
    
    /**
     * 初始化Agent
     */
    void initialize();
}