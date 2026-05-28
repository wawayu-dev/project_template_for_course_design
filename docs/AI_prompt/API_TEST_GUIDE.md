# API 测试指南

本文档用于记录并维护系统中已开发的接口测试说明。

## 1. 账号管理模块 (AuthController)

### 1.1 发送注册短信验证码
- **所属 Controller**：`AuthController`
- **请求方式**：`POST`
- **请求 URL**：`/auth/sendCode`
- **鉴权要求**：公开接口，无需 Token
- **请求体 (JSON)**：
  ```json
  {
    "phone": "13800138000"
  }
  ```
- **响应说明**：
  ```json
  {
    "code": 200,
    "message": "验证码发送成功",
    "data": null
  }
  ```

### 1.2 用户注册
- **所属 Controller**：`AuthController`
- **请求方式**：`POST`
- **请求 URL**：`/auth/register`
- **鉴权要求**：公开接口，无需 Token
- **请求体 (JSON)**：
  ```json
  {
    "phone": "13800138000",
    "code": "123456",
    "password": "password123",
    "idType": 1,
    "idNumber": "110105199001011234",
    "realName": "张三"
  }
  ```
- **响应说明**：
  ```json
  {
    "code": 200,
    "message": "注册成功",
    "data": null
  }
  ```

### 1.3 用户登录
- **所属 Controller**：`AuthController`
- **请求方式**：`POST`
- **请求 URL**：`/auth/login`
- **鉴权要求**：公开接口，无需 Token
- **请求体 (JSON)**：
  ```json
  {
    "phone": "13800138000",
    "password": "password123"
  }
  ```
- **响应说明**：
  ```json
  {
    "code": 200,
    "message": "登录成功",
    "data": "a34b22c1-d890-4412-a8c9-123456789abc"
  }
  ```

### 1.4 退出登录
- **所属 Controller**：`AuthController`
- **请求方式**：`POST`
- **请求 URL**：`/auth/logout`
- **鉴权要求**：需要 Token
- **响应说明**：
  ```json
  {
    "code": 200,
    "message": "退出成功",
    "data": null
  }
  ```

### 1.5 发送找回密码验证码
- **所属 Controller**：`AuthController`
- **请求方式**：`POST`
- **请求 URL**：`/auth/sendResetCode`
- **鉴权要求**：公开接口，无需 Token
- **请求体 (JSON)**：
  ```json
  {
    "phone": "13800138000"
  }
  ```
- **响应说明**：
  ```json
  {
    "code": 200,
    "message": "验证码发送成功",
    "data": null
  }
  ```

### 1.6 找回并重置密码
- **所属 Controller**：`AuthController`
- **请求方式**：`POST`
- **请求 URL**：`/auth/resetPassword`
- **鉴权要求**：公开接口，无需 Token
- **请求体 (JSON)**：
  ```json
  {
    "phone": "13800138000",
    "code": "123456",
    "newPassword": "newPassword123"
  }
  ```
- **响应说明**：
  ```json
  {
    "code": 200,
    "message": "密码重置成功",
    "data": null
  }
  ```

### 1.7 登录状态下修改密码
- **所属 Controller**：`UserController`
- **请求方式**：`POST`
- **请求 URL**：`/user/updatePassword`
- **鉴权要求**：需要 Token
- **请求体 (JSON)**：
  ```json
  {
    "oldPassword": "oldPassword123",
    "newPassword": "newPassword456"
  }
  ```
- **响应说明**：
  ```json
  {
    "code": 200,
    "message": "密码修改成功，请重新登录",
    "data": null
  }
  ```

## 2. 申报管理模块 (DeclarationController)

### 2.1 暂存/保存申报信息
- **所属 Controller**：`DeclarationController`
- **请求方式**：`POST`
- **请求 URL**：`/declaration/saveDraft`
- **鉴权要求**：需要 Token
- **请求体 (JSON)**：
  ```json
  {
    "category": 1,
    "declareType": 1,
    "workTitle": "测试作品标题",
    "workDescription": "这是一个很棒的作品",
    "workUrl": "https://example.com/work",
    "contactName": "李四",
    "contactPhone": "13900139000",
    "idNumber": "110105199001011234"
  }
  ```
- **响应说明**：
  ```json
  {
    "code": 200,
    "message": "暂存成功",
    "data": null
  }
  ```

### 2.2 提交申报
- **所属 Controller**：`DeclarationController`
- **请求方式**：`POST`
- **请求 URL**：`/declaration/submit`
- **鉴权要求**：需要 Token
- **请求体 (JSON)**：
  ```json
  {
    "category": 1,
    "declareType": 1,
    "workTitle": "测试作品标题",
    "workDescription": "这是一个很棒的作品",
    "workUrl": "https://example.com/work",
    "contactName": "李四",
    "contactPhone": "13900139000",
    "idNumber": "110105199001011234",
    "idCardFrontUrl": "http://127.0.0.1:9000/five100/front.jpg",
    "idCardBackUrl": "http://127.0.0.1:9000/five100/back.jpg"
  }
  ```
- **响应说明**：
  ```json
  {
    "code": 200,
    "message": "提交成功",
    "data": null
  }
  ```

## 3. 文件存储模块 (FileController)

### 3.1 文件/图片上传
- **所属 Controller**：`FileController`
- **请求方式**：`POST`
- **请求 URL**：`/file/upload`
- **鉴权要求**：需要 Token
- **请求体 (FormData)**：
  - `file`: (文件对象)
- **响应说明**：
  ```json
  {
    "code": 200,
    "message": "上传成功",
    "data": "http://127.0.0.1:9000/five100/2026/05/28/abcd1234.jpg"
  }
  ```