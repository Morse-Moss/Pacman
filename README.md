# Pacman AI Visualizer

一个基于 Spring Boot + React 的吃豆人 AI 算法可视化平台，支持多种搜索算法和对抗算法的实时演示。

## 项目简介

本项目将经典的吃豆人游戏与多种 AI 算法结合，提供了一个直观的可视化界面来展示不同算法的运行过程和效果。用户可以实时观察算法的搜索路径、决策过程，并对比不同算法的性能表现。

## 技术栈

### 后端
- **Java 17+**
- **Spring Boot 3.2.0** - REST API 框架
- **Maven** - 项目管理和构建工具
- **Lombok** - 简化 Java 代码

### 前端
- **React 18** - UI 框架
- **TypeScript** - 类型安全
- **Vite** - 构建工具
- **Canvas API** - 游戏渲染

## 支持的算法

### Pacman 算法
- **DFS (深度优先搜索)** - 基础搜索算法
- **BFS (广度优先搜索)** - 最短路径搜索
- **A*** - 启发式搜索算法
- **MiniMax** - 极小化极大算法
- **MiniMax2** - 优化版 MiniMax
- **Alpha-Beta** - Alpha-Beta 剪枝算法

### Ghost 算法
- **GhostChasePacman** - 基础追踪算法
- **GhostChasePacman2** - 优化追踪算法

## 项目结构

```
PAC/
├── 01-Pacman/              # 核心游戏引擎（Java）
│   ├── src/
│   │   └── com/cskaoyan/pacman/
│   │       ├── agent/      # AI 算法实现
│   │       ├── model/      # 游戏模型
│   │       ├── status/     # 游戏状态
│   │       └── util/       # 工具类
│   └── map/                # 地图文件
│
├── 02-pacman-api/          # Spring Boot REST API
│   └── src/main/java/com/cskaoyan/pacmanapi/
│       ├── controller/     # REST 控制器
│       ├── service/        # 业务逻辑
│       ├── dto/            # 数据传输对象
│       └── session/        # 游戏会话管理
│
└── 03-pacman-ui/           # React 前端
    └── src/
        ├── components/     # React 组件
        ├── hooks/          # 自定义 Hooks
        ├── api/            # API 客户端
        └── types/          # TypeScript 类型定义
```

## 功能特性

### 核心功能
- ✅ 多种 AI 算法实时演示
- ✅ 算法搜索路径可视化
- ✅ 游戏状态实时更新
- ✅ 支持多个地图场景

### 交互功能
- ✅ 播放/暂停控制
- ✅ 单步执行模式
- ✅ 动画速度调节（50ms - 500ms）
- ✅ 游戏重置
- ✅ 实时切换地图和算法
- ✅ 键盘快捷键支持
- ✅ 友好的错误提示
- ✅ 加载状态指示

### 键盘快捷键
- `Space` - 暂停/继续
- `→` (右箭头) - 单步前进
- `Ctrl+R` - 重置游戏

### 可视化元素
- 🟦 蓝色方块 - 墙壁
- 🟡 黄色圆点 - 食物
- 🟡 黄色圆形 - Pacman
- 🔴 红色圆形 - Ghost
- 🟨 半透明黄色 - Pacman 搜索遍历节点
- 🟥 半透明红色 - Ghost 搜索遍历节点
- 🟩 绿色方块 - 规划路径

## 快速开始

### 环境要求
- JDK 17 或更高版本
- Node.js 16 或更高版本
- Maven 3.6+

### 后端启动

**方式 1：使用 IntelliJ IDEA（推荐）**

1. 打开 IDEA，File → Open → 选择 `02-pacman-api`
2. 等待 Maven 依赖下载完成
3. 找到 `PacmanApiApplication.java`
4. 右键 → Run（会自动使用配置好的 Working Directory）

**方式 2：使用 Maven 命令行**

```bash
cd 02-pacman-api
mvn spring-boot:run
```

后端将在 `http://localhost:8080` 启动

### 前端启动

1. 进入 UI 目录
```bash
cd 03-pacman-ui
```

2. 安装依赖
```bash
npm install
```

3. 启动开发服务器
```bash
npm run dev
```

前端将在 `http://localhost:5173` 启动

## API 接口

### 游戏控制
- `POST /api/game/start` - 开始新游戏
- `GET /api/game/{id}/state` - 获取游戏状态
- `POST /api/game/{id}/tick` - 执行一步
- `POST /api/game/{id}/step?n=N` - 执行 N 步
- `POST /api/game/{id}/pause` - 暂停/继续
- `POST /api/game/{id}/reset` - 重置游戏
- `DELETE /api/game/{id}` - 删除会话

### 元数据
- `GET /api/meta/maps` - 获取可用地图列表
- `GET /api/meta/agents` - 获取可用算法列表

## 核心实现

### 边界检查与安全性
所有移动和路径规划都经过严格的边界检查，防止数组越界：
```java
if (childCoordinate.x < 0 || childCoordinate.x >= walls.length ||
    childCoordinate.y < 0 || childCoordinate.y >= walls[0].length) {
    continue;
}
```

### 状态清理
每次重新规划路径前清空历史遍历节点，确保算法基于当前状态决策：
```java
public void setPlan(GameStatus gameStatus) {
    if(routerPlan == null || routerPlan.isEmpty()){
        pacmanTraversedNodes.clear();  // 清空历史
        routerPlan = agent.getPlan(gameStatus);
    }
}
```

### 异步动画循环
使用 `setTimeout` 递归调用，等待每次 tick 完成后再发送下一个请求：
```typescript
const loop = async () => {
  if (cancelled || !enabledRef.current) return;
  await tick();  // 等待完成
  if (cancelled || !enabledRef.current) return;
  timeoutRef.current = window.setTimeout(loop, speedRef.current);
};
```

### Null 安全
所有递归算法（MiniMax、Alpha-Beta）都添加了完整的 null 检查：
```java
ScorePosition result = min(depth, nextGameStatus);
if (result == null) {
    continue;  // 跳过无效结果
}
```

## 技术亮点

### 后端
- 会话管理：支持多个并发游戏会话
- 自动清理：30分钟无活动的会话自动清理
- 算法注册：动态加载和注册 AI 算法
- 地图管理：支持自定义地图文件

### 前端
- 响应式设计：适配不同屏幕尺寸
- 状态管理：使用 React Hooks 管理复杂状态
- 性能优化：Canvas 渲染优化，避免不必要的重绘
- 用户体验：加载状态、错误提示、键盘快捷键

## 配置说明

### 后端配置
编辑 `02-pacman-api/src/main/resources/application.properties`：
```properties
# 服务器端口
server.port=8080

# 地图文件目录（相对于 Working Directory）
pacman.maps-dir=map
```

### 前端配置
编辑 `03-pacman-ui/src/api/gameApi.ts`：
```typescript
const BASE_URL = 'http://localhost:8080/api';
```

## 常见问题

### Q: 后端启动失败，提示找不到地图文件？
A: 确保 Working Directory 设置为 `01-Pacman` 目录，或在 `application.properties` 中配置正确的地图路径。

### Q: 前端无法连接后端？
A: 检查后端是否已启动，端口是否为 8080，前端 API 配置是否正确。

### Q: 游戏运行时出现 NullPointerException？
A: 已在最新版本中修复，确保使用最新代码。

### Q: 高速运行时 AI 撞墙？
A: 已在最新版本中修复，通过清空历史遍历节点解决。

## 性能优化

- ✅ 会话自动清理（30分钟无活动）
- ✅ 前端状态管理优化
- ✅ Canvas 渲染优化
- ✅ API 请求防抖
- ✅ 算法路径缓存

## 许可证

MIT License
AI生成的哈不关我的事