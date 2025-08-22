# Traditional Festival Greeting Assistant - Frontend

This is the frontend application for the Traditional Festival Greeting Assistant.

## Project Structure

```
frontend/
├── src/
│   ├── assets/          # 静态资源
│   ├── components/      # 可复用组件
│   ├── views/           # 页面视图
│   ├── router/          # 路由配置
│   ├── store/           # 状态管理
│   ├── services/        # API服务
│   ├── utils/           # 工具函数
│   ├── App.vue          # 根组件
│   └── main.ts          # 入口文件
├── public/              # 公共资源
├── index.html           # HTML模板
├── package.json         # 项目配置
├── tailwind.config.js   # Tailwind配置
├── postcss.config.js    # PostCSS配置
└── tsconfig.json        # TypeScript配置
```

## Tech Stack

- Vue 3 (Composition API)
- TypeScript
- Vite
- Tailwind CSS
- Vue Router
- Pinia (状态管理)
- Axios (HTTP客户端)

## Getting Started

### Prerequisites

- Node.js 16+
- npm 7+

### Installation

1. Clone the repository
2. Navigate to the frontend directory
3. Install dependencies:

```bash
npm install
```

### Development

Start the development server:

```bash
npm run dev
```

The application will be available at http://localhost:5173

### Building for Production

```bash
npm run build
```

The built files will be in the `dist` directory.

### Preview Production Build

```bash
npm run preview
```

## Features

- Responsive design with Tailwind CSS
- User authentication (login/signup)
- Route management with Vue Router
- State management with Pinia
- TypeScript support
- Component-based architecture

## Project Setup

1. Main entry point: `src/main.ts`
2. Root component: `src/App.vue`
3. Routing: `src/router/index.ts`
4. State management: `src/store/`
5. API services: `src/services/`
6. Reusable components: `src/components/`
7. Page views: `src/views/`

## Styling

The project uses Tailwind CSS for styling. Custom styles can be added to:
- `src/style.css` for global styles
- Component-scoped styles in `.vue` files
- Tailwind configuration in `tailwind.config.js`

## Routing

Routes are defined in `src/router/index.ts`. The current routes include:
- `/` - Home page
- `/about` - About page

## State Management

The project uses Pinia for state management. The main store is located at `src/store/authStore.ts` for authentication-related state.