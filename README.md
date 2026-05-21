# Spring Boot Web Application Example

This is a modern Java web application example built with Spring Boot 3.3.2, a powerful framework that simplifies the development of production-ready applications.

## Project Description

This project creates a lightweight, RESTful web service using Spring Boot. The application demonstrates Spring Boot's auto-configuration capabilities and embedded application server. The server listens on port 8080 and can be easily extended to create RESTful endpoints. Spring Boot's opinionated approach reduces boilerplate code and configuration, allowing developers to focus on business logic rather than infrastructure concerns.

## Environment

This project runs on a Debian 12 system with Java 17 and Spring Boot 3.3.2, which is pre-configured in the Devbox environment. You don't need to worry about setting up Java, Maven, or Spring Boot dependencies yourself. The development environment includes all necessary tools for building and running Spring Boot applications. If you need to make adjustments to match your specific requirements, you can modify the configuration files accordingly.

## Project Execution

**Development mode:** For normal development environment, simply enter Devbox and run `bash entrypoint.sh` in the terminal. This will compile and start the Spring Boot application using Maven's spring-boot:run command.

**Production mode:** After release, the project will be automatically packaged into a Docker image and deployed according to the `entrypoint.sh` script with production parameters (run `bash entrypoint.sh production`). This will build a clean production JAR and run the application.


DevBox: Code. Build. Deploy. We've Got the Rest.

With DevBox, you can focus entirely on writing great code while we handle the infrastructure, scaling, and deployment. Seamless development from start to production. 

## Introduction to the Chinese version

后端使用
数据库：本项目使用https://hzh.sealos.run/的MYSQL数据库
        表格数据 总共涉及5张表 建表sql如下：
        1 
        CREATE TABLE dept (
    id INT AUTO_INCREMENT PRIMARY KEY COMMENT '部门ID（唯一标识，自增主键）',
    name VARCHAR(10) NOT NULL UNIQUE COMMENT '部门名称',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后操作时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='部门信息表';
        2
        CREATE TABLE emp (
    id INT AUTO_INCREMENT PRIMARY KEY COMMENT '员工ID',
    username VARCHAR(20) NOT NULL UNIQUE COMMENT '用户名（2-20位）',
    password VARCHAR(64) DEFAULT '123456' COMMENT '登录密码',
    name VARCHAR(10) NOT NULL COMMENT '姓名（2-10位）',
    gender TINYINT COMMENT '性别, 1: 男, 2: 女',
    phone CHAR(11) NOT NULL UNIQUE COMMENT '手机号（11位）',
    position TINYINT COMMENT '职位, 1: 班主任, 2: 讲师, 3: 学工主管, 4: 教研主管, 5: 咨询师',
    salary INT COMMENT '薪资（整数存储）',
    image VARCHAR(255) COMMENT '头像路径',
    hire_date DATE COMMENT '入职日期',
    dept_id INT COMMENT '所属部门ID',
    create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后操作时间'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='员工信息表';
        3
      CREATE TABLE emp_expr (
    id INT AUTO_INCREMENT PRIMARY KEY COMMENT '经历ID',
    emp_id INT COMMENT '关联员工的ID',
    company VARCHAR(50) COMMENT '公司名称',
    position VARCHAR(50) COMMENT '担任职位',
    start_date DATE COMMENT '开始日期',
    end_date DATE COMMENT '结束日期'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='员工工作经历表';
        4
      CREATE TABLE class (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    name VARCHAR(50) NOT NULL UNIQUE COMMENT '班级名称，唯一',
    classroom INT COMMENT '教室编号',
    teacher_id INT COMMENT '班主任ID',
    start_date DATE COMMENT '开课时间',
    end_date DATE COMMENT '结课时间',
    status TINYINT DEFAULT 0 COMMENT '班级状态：0-未开班，1-在读，2-已结课'
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '班级信息表';
        5
      CREATE TABLE student (
    id INT PRIMARY KEY AUTO_INCREMENT COMMENT '学生主键ID',
    stu_name VARCHAR(20) NOT NULL COMMENT '学生姓名',
    stu_no CHAR(8) NOT NULL UNIQUE COMMENT '8位学号，唯一',
    gender TINYINT COMMENT '性别：1男 2女',
    phone CHAR(11) COMMENT '11位手机号',
    id_card CHAR(18) COMMENT '18位身份证号',
    education TINYINT COMMENT '最高学历：1初中以下 2初中 3高中 4本科 5硕士 6博士及以上',
    graduate_date DATE COMMENT '毕业时间',
    class_id INT COMMENT '所属班级ID，关联班级表id'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生信息表';
      产品原型图片可以ai生成 根据生成的产品原型ai生成接口文档 交给cursor开发

