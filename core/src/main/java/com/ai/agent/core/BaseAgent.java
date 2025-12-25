package com.ai.agent.core;

import com.ai.agent.common.util.CommonUtils;

/**
 * Agent基础实现类
 */
public abstract class BaseAgent implements Agent {
    
    protected String name;
    
    public BaseAgent(String name) {
        this.name = name;
    }
    
    @Override
    public String getName() {
        return this.name;
    }
    
    @Override
    public void initialize() {
        System.out.println(CommonUtils.format("Agent [{}] 初始化完成", this.name));
    }
    
    /**
     * 模板方法，定义Agent执行的基本流程
     * @param input 输入参数
     * @return 执行结果
     */
    @Override
    public final String execute(String input) {
        if (CommonUtils.isEmpty(input)) {
            return "输入不能为空";
        }
        
        System.out.println(CommonUtils.format("Agent [{}] 开始执行", this.name));
        String result = doExecute(input);
        System.out.println(CommonUtils.format("Agent [{}] 执行完成", this.name));
        
        return result;
    }
    
    /**
     * 具体的执行逻辑，由子类实现
     * @param input 输入参数
     * @return 执行结果
     */
    protected abstract String doExecute(String input);
}