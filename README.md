# PLC 梯形图仿真器 · Android 离线版

整个仿真器页面打包在 `app/src/main/assets/index.html` 里，App 安装后完全离线运行，程序会自动保存在平板上。

## 方法一：用 GitHub 自动打包（不用装任何软件，推荐）

1. 登录 GitHub，点右上角 **+ → New repository**，随便起名（例如 `plc-simulator`），选 Public 或 Private 都可以，点 **Create repository**。
2. 在新仓库页面点 **uploading an existing file**，把这个文件夹里的**所有内容**拖进去（包括 `app`、`gradle` 文件夹和 `gradlew` 等文件），点 **Commit changes**。
3. 打包流程文件 `.github/workflows/build-apk.yml` 是隐藏文件夹，Mac 和部分电脑拖不进去。如果仓库里没有 `.github` 文件夹：
   - 点仓库上方的 **Actions → set up a workflow yourself**，
   - 把 `build-apk.yml` 的全部内容复制粘贴进去，点 **Commit changes**。
4. 打开 **Actions** 页，等 “Build APK” 变成绿色 ✓（大约 3–5 分钟）。
5. 点进这次运行，在页面最下面 **Artifacts** 里下载 `PLC-Simulator-APK`，解压后得到 `PLC-Simulator.apk`。
6. 把 APK 传到平板上，点它安装。第一次安装时，安卓会提示“允许安装未知来源应用”，允许即可。

以后要更新页面，只要把新的 `index.html` 上传覆盖到 `app/src/main/assets/` 里，GitHub 会自动重新打包。

## 方法二：用 Android Studio 打包

1. 安装 Android Studio，选 **Open**，打开这个文件夹，等它同步完成（第一次需要联网下载组件）。
2. 菜单 **Build → Build App Bundle(s) / APK(s) → Build APK(s)**。
3. 完成后点提示里的 **locate**，APK 在 `app/build/outputs/apk/` 里。

## 说明

- 应用名：PLC 仿真器；包名：`com.plcsim.app`；支持 Android 7.0 及以上。
- APK 使用调试签名，适合自己和学生安装，不适合直接上架应用商店。
- 不需要任何权限（只用了震动，用于长按拖动时的反馈）。
