# AI Agent 学习项目

这是一个用于学习AI Agent开发的Maven多模块项目，采用JDK 17和Hutool工具类库。

## 项目结构

- `common`: 通用工具类和基础组件
- `core`: AI Agent核心框架
- `examples`: 学习示例代码

## 技术栈

- JDK 17
- Maven 3.8+
- Hutool工具类库
- JUnit 5

## 快速开始

1. 克隆项目
2. 使用Maven编译：
   ```bash
   mvn clean compile
   ```
3. 运行测试：
   ```bash
   mvn test
   ```
4. 打包：
   ```bash
   mvn package
   ```

## 示例运行

运行示例Agent：

```bash
# 运行简单回声Agent
mvn exec:java -pl examples -Dexec.mainClass="com.ai.agent.examples.SimpleEchoAgent"

# 运行多Agent协作示例
mvn exec:java -pl examples -Dexec.mainClass="com.ai.agent.examples.MultiAgentExample"
```

## 项目特点

1. 采用多模块架构，便于模块化开发
2. 集成Hutool工具类，提供丰富的工具方法
3. 基于模板方法模式设计的Agent框架
4. 完整的测试覆盖