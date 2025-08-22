# 项目配置说明

## 1. 数据库配置

### MySQL服务器设置
您需要确保：
1. MySQL服务器正在运行
2. 创建了名为 `festival_greeting` 的数据库
3. 有正确的用户名和密码
(已经创建)

### 创建数据库的SQL命令
```sql
CREATE DATABASE festival_greeting CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 数据库连接参数说明
在 `application.yml` 文件中：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/festival_greeting?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai&allowPublicKeyRetrieval=true
    username: root
    password: Lly214412!
    driver-class-name: com.mysql.cj.jdbc.Driver
```

## 2. JWT配置

### 安全密钥设置
在 `application.yml` 文件中：
```yaml
app:
  jwt:
    secret: K7$mN9#pQ2&sT5*vW8%zX1&yU6^bC3*aD7#eF1$hG4!jK8@mN1#pQ4&sT7*vW3%zX6&yU
  9^bC2*aD5#eF8$hG1!jK4@mN7#pQ2&sT5*vW8%zX1&yU6^bC3*aD7#eF1$hG4!jK
    expiration: 86400000 # 24小时，单位为毫秒
```

## 3. 邮件服务配置

### Gmail配置示例
在 `application.yml` 文件中：
```yaml
spring:
  mail:
    host: smtp.qq.com
    port: 587
    username: 2220295204@qq.com
    password: hqbpbxnfiyueebeh
    properties:
      mail:
        smtp:
          auth: true
          starttls:
            enable: true
```

### 其他邮件服务商配置
如果您使用其他邮件服务商，请相应修改 `host` 和 `port` 参数。

## 4. 启动前检查清单

- [ ] MySQL服务已启动
- [ ] 数据库已创建
- [ ] 数据库用户名和密码正确
- [ ] JWT密钥已设置为安全值
- [ ] 邮件服务配置正确
- [ ] 所有端口未被其他应用占用

## 5. 常见问题解决

### 连接被拒绝
1. 检查MySQL服务是否正在运行
2. 检查端口号是否正确（默认3306）
3. 检查防火墙设置

### 认证失败
1. 检查用户名和密码
2. 确保用户有访问数据库的权限
3. 如果使用Gmail，需要使用应用密码而不是登录密码

### SSL问题
如果遇到SSL相关错误，可以尝试在数据库URL中添加：
```
&useSSL=false&allowPublicKeyRetrieval=true
```