# fix_create_genshin_hoax (不下载原神修复)

阻止 [Create: Genshin Impact](https://modrinth.com/dashboard/projects) 在安装机械动力后自动打开原神下载页面。

## 套娃链

```
create（机械动力）                  — 原版机械动力
    ↓ 安装下面这个
create_genshin_impact              — 检测到机械动力 → 打开原神官网下载页
    ↓ 安装本 mod
fix_create_genshin_hoax            — Mixin 阻止自动下载
    ↓ ???
下一个整活等你来
```

原 mod 做的事：`Util.getPlatform().openUri("https://ys-api.mihoyo.com/event/download_porter/link/ys_cn/official/pc_backup319")`

我们做的事：Mixin 直接 cancel 掉，浏览器不会弹。

## 技术原理

Mixin 注入 `DownloadGenshinImpactProcedure.execute()`，入口处直接 cancel，URL 永远不会被打开。

目标类直接引用——`create_genshin_impact` 存在则生效，不存在则自动跳过，无副作用。

## 构建

```bash
gradlew jar
```

产物在 `build/libs/`。

## 许可

MIT License
