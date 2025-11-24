# 个人体质跟踪及数据可视化系统

基于Spring Boot后端和Vue 3前端的个人健康管理系统，集成DeepSeek AI作为个人教练，提供个性化训练计划和饮食建议。

## 技术栈

### 后端
- Spring Boot 3.x
- Java 21
- H2 数据库
- Spring Data JPA
- WebFlux (用于DeepSeek API调用)

### 前端
- Vue 3
- TypeScript
- Vite
- Pinia (状态管理)
- Vue Router
- Chart.js (数据可视化)
- Axios (HTTP客户端)

### AI集成
- DeepSeek API

## 项目结构

```
.
├── backend/                 # Spring Boot后端
│   ├── src/main/java/
│   │   └── com/healthtracker/
│   │       ├── controller/  # REST API控制器
│   │       ├── service/     # 业务逻辑层
│   │       ├── repository/  # 数据访问层
│   │       ├── entity/      # 实体类
│   │       ├── dto/         # 数据传输对象
│   │       └── config/      # 配置类
│   └── pom.xml
├── frontend/                # Vue 3前端
│   ├── src/
│   │   ├── views/          # 页面组件
│   │   ├── components/     # 可复用组件
│   │   ├── services/       # API服务
│   │   ├── stores/         # 状态管理
│   │   └── types/          # TypeScript类型
│   └── package.json
└── README.md
```

## 功能特性

1. **健康数据管理**
   - 记录体重、身高、BMI、年龄
   - 记录生命体征（心率、血压、血糖）

2. **运动记录**
   - 记录运动类型、时长、强度
   - 计算卡路里消耗
   - 运动数据统计

3. **AI个人教练**
   - 基于DeepSeek AI的智能对话
   - 生成个性化训练计划
   - 提供饮食建议

4. **数据可视化**
   - 体重/BMI趋势图
   - 运动数据统计图表
   - 生命体征变化图表

5. **仪表板**
   - 健康数据概览
   - 最近运动记录
   - 快速数据录入

## 环境要求

- Java 21+
- Node.js 18+
- Maven 3.6+
- DeepSeek API密钥

## 安装和运行

### 后端设置

1. 进入后端目录：
```bash
cd backend
```

2. 配置DeepSeek API密钥：
   在 `application.yml` 中设置环境变量 `DEEPSEEK_API_KEY`，或直接在配置文件中设置：
```yaml
deepseek:
  api:
    key: your-deepseek-api-key
```

3. 运行后端：
```bash
mvn spring-boot:run
```

后端将在 `http://localhost:8080` 启动。

### 前端设置

1. 进入前端目录：
```bash
cd frontend
```

2. 安装依赖：
```bash
npm install
```

3. 运行开发服务器：
```bash
npm run dev
```

前端将在 `http://localhost:5173` 启动。

## 数据库

系统使用H2数据库，数据文件存储在 `backend/data/healthtracker.mv.db`。

可以通过 `http://localhost:8080/h2-console` 访问H2控制台：
- JDBC URL: `jdbc:h2:file:./data/healthtracker`
- 用户名: `sa`
- 密码: (留空)

## API端点

### 健康数据
- `GET /api/health-data` - 获取所有健康数据
- `POST /api/health-data` - 创建健康数据
- `GET /api/health-data/{id}` - 获取指定健康数据
- `PUT /api/health-data/{id}` - 更新健康数据
- `DELETE /api/health-data/{id}` - 删除健康数据

### 生命体征
- `GET /api/vitals` - 获取所有生命体征
- `POST /api/vitals` - 创建生命体征记录
- `GET /api/vitals/recent` - 获取最近的生命体征

### 运动记录
- `GET /api/exercises` - 获取所有运动记录
- `POST /api/exercises` - 创建运动记录
- `GET /api/exercises/summary` - 获取运动统计

### AI教练
- `POST /api/ai-coach/chat` - AI对话

### 训练计划
- `GET /api/training-plans` - 获取所有训练计划
- `POST /api/training-plans/generate` - 生成训练计划

### 仪表板
- `GET /api/dashboard` - 获取仪表板数据

## 使用说明

1. **录入健康数据**：在"健康数据"页面录入体重、身高、年龄等信息
2. **记录运动**：在"运动记录"页面记录每次运动
3. **咨询AI教练**：在"AI教练"页面与AI对话，获取训练和饮食建议
4. **查看可视化**：在"数据可视化"页面查看各种图表
5. **查看仪表板**：在首页查看整体健康数据概览

## 注意事项

1. 首次运行前需要配置DeepSeek API密钥
2. H2数据库使用文件模式，数据会持久化保存
3. 前端开发服务器已配置代理，可直接访问后端API
4. 所有日期字段使用ISO格式

## 开发

### 后端开发
- 使用Maven管理依赖
- 代码热重载需要IDE支持或使用Spring Boot DevTools

### 前端开发
- 使用Vite进行快速开发
- 支持TypeScript类型检查
- 使用Pinia进行状态管理

## 许可证

MIT License

