# AGENTS.md — Android-Design-System

本仓库是面向 **Kotlin + Jetpack Compose · Material Design 3** 的原生 Android 设计体系标准库。

## 场景一：基于本规范开发 / 审查具体 Android App
在修改任何 Android UI 代码之前，必须依次读取：
1. [04-ai-workflow/AI_INSTRUCTIONS.md](./04-ai-workflow/AI_INSTRUCTIONS.md)（8 阶段流程、等待确认硬卡点、7 条工程保护红线）
2. [02-android-design-system/DESIGN.md](./02-android-design-system/DESIGN.md) 与 [02-android-design-system/TOKENS.json](./02-android-design-system/TOKENS.json)
3. 目标项目自身的定制模板（对应 [05-project-template/](./05-project-template/PRODUCT_PROFILE.md)）
4. 按界面需求加读 [03-compose-architecture/](./03-compose-architecture/COMPOSE_UI.md) 相关实现规范

## 场景二：维护或升级本设计系统本身
1. **严格解耦**：[02-android-design-system/](./02-android-design-system/DESIGN.md) 严禁出现 Compose 代码标识符；[03-compose-architecture/](./03-compose-architecture/COMPOSE_UI.md) 必须 1:1 映射 Token。
2. **零品牌色预设**：通用规范与 `TOKENS.json` 不预设品牌 Hex 色值。
3. **修改后必跑自检**：
   ```powershell
   powershell -ExecutionPolicy Bypass -File scripts/verify_design_system.ps1
   ```
