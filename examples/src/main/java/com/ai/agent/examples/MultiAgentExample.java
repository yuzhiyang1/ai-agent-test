package com.ai.agent.examples;

import com.ai.agent.core.Agent;

/**
 * 多Agent协作示例
 */
public class MultiAgentExample {
    
    public static void main(String[] args) {
        // 创建多个不同类型的Agent
        Agent echoAgent = new SimpleEchoAgent("EchoAgent");
        Agent upperCaseAgent = new UpperCaseAgent("UpperCaseAgent");
        Agent reverseAgent = new ReverseAgent("ReverseAgent");
        
        // 初始化所有Agent
        echoAgent.initialize();
        upperCaseAgent.initialize();
        reverseAgent.initialize();
        
        String input = "Hello, AI Agent Development!";
        
        // 通过多个Agent处理输入
        String echoResult = echoAgent.execute(input);
        System.out.println("第一次处理结果: " + echoResult);
        
        String upperCaseResult = upperCaseAgent.execute(echoResult);
        System.out.println("第二次处理结果: " + upperCaseResult);
        
        String reverseResult = reverseAgent.execute(upperCaseResult);
        System.out.println("最终处理结果: " + reverseResult);
    }
    
    /**
     * 转换为大写的Agent
     */
    static class UpperCaseAgent extends com.ai.agent.core.BaseAgent {
        
        public UpperCaseAgent(String name) {
            super(name);
        }
        
        @Override
        protected String doExecute(String input) {
            return input.toUpperCase();
        }
    }
    
    /**
     * 反转字符串的Agent
     */
    static class ReverseAgent extends com.ai.agent.core.BaseAgent {
        
        public ReverseAgent(String name) {
            super(name);
        }
        
        @Override
        protected String doExecute(String input) {
            return new StringBuilder(input).reverse().toString();
        }
    }
}