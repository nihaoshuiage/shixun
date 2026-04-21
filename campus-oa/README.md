# 校园OA系统后端

## 项目简介

本项目是基于Spring Boot框架开发的校园OA系统后端，包含学生管理、教学管理、行政办公、科研管理、后勤服务五大模块。

## 技术栈

- **框架**: Spring Boot 2.7.14
- **数据库**: MySQL
- **ORM**: Spring Data JPA
- **安全**: Spring Security
- **构建工具**: Maven

## 项目结构

```
campus-oa/
├── src/
│   ├── main/
│   │   ├── java/com/campus/oa/
│   │   │   ├── config/          # 配置类
│   │   │   ├── controller/      # 控制器层
│   │   │   ├── entity/          # 实体类
│   │   │   ├── repository/      # 数据访问层
│   │   │   ├── service/         # 服务层
│   │   │   │   └── impl/        # 服务实现类
│   │   │   └── CampusOaApplication.java  # 主应用类
│   │   └── resources/
│   │       └── application.yml  # 配置文件
│   └── test/                    # 测试代码
└── pom.xml                      # Maven配置文件
```

## 核心模块

### 1. 学生管理模块
- 实习材料提交与审核
- 异常学生跟踪管理
- 奖学金/助学金申请审核
- 学籍异动申请
- 毕业生就业材料管理
- 学生请假管理

### 2. 教学管理模块
- 课程标准评审
- 教学计划制定与调整
- 作业/实验报告提交与批改
- 考勤管理
- 调课/代课申请
- 学生成绩录入与查询

### 3. 行政办公模块
- 公文流转与审批
- 会议管理
- 办公用品申领与发放
- 出差申请与报销
- 公章使用申请

### 4. 科研管理模块
- 课题申报材料评审
- 科研项目过程管理
- 科研经费使用申请
- 论文/专利成果登记

### 5. 后勤服务模块
- 教室/实验室预约使用
- 校园设施维修申请
- 宿舍管理
- 校园卡业务办理

## 快速开始

### 环境要求
- JDK 8+
- Maven 3.6+
- MySQL 5.7+

### 数据库配置

修改 `application.yml` 文件中的数据库连接信息：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/campus_oa?useUnicode=true&characterEncoding=utf-8&useSSL=false&serverTimezone=Asia/Shanghai
    username: your_username
    password: your_password
```

### 构建项目

```bash
mvn clean install -Dmaven.test.skip=true
```

### 运行项目

```bash
java -jar target/campus-oa-1.0.0.jar
```

### API接口

项目启动后，API接口可通过以下地址访问：
- `http://localhost:8080/api/users` - 用户管理
- `http://localhost:8080/api/students` - 学生管理
- `http://localhost:8080/api/courses` - 课程管理
- `http://localhost:8080/api/homeworks` - 作业管理
- `http://localhost:8080/api/documents` - 公文管理
- `http://localhost:8080/api/research-projects` - 科研项目管理
- `http://localhost:8080/api/classroom-reservations` - 教室预约管理

## 安全说明

系统集成了Spring Security进行权限控制，默认配置为允许所有API访问。在生产环境中，请根据实际需求配置更严格的权限控制。

## 许可证

MIT License
