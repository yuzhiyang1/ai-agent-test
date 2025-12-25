package com.ai.agent.examples;

import com.ai.agent.core.BaseAgent;

/**
 * 简单的回声Agent示例
 * 这个Agent会将输入的内容加上前缀返回
 */
public class SimpleEchoAgent extends BaseAgent {
    
    public SimpleEchoAgent(String name) {
        super(name);
    }
    
    @Override
    protected String doExecute(String input) {
        // 实现具体的执行逻辑
        return "Echo: " + input;
    }
    
    public static void main(String[] args) {
        // 创建并使用示例Agent
        SimpleEchoAgent agent = new SimpleEchoAgent("EchoAgent");
        agent.initialize();
        
        String result = agent.execute("Hello, AI Agent!");
        System.out.println("结果: " + result);
    }
}