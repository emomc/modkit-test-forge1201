# EMC Test Forge — 开发说明

本项目由 EMC ModKit 生成，版本已固定，便于以后复现：

- Minecraft：1.20.1
- 加载器：forge
- Java：17
- Gradle：8.8
- Forge：47.4.29

## 构建

```bat
gradlew.bat build
```

产物在 build/libs/ 下.

## 运行

```bat
gradlew.bat runClient
gradlew.bat runServer
```

数据生成：

```bat
gradlew.bat runDatagen
```

## 目录

- src/main/java/：源代码
- src/main/resources/：资源与模组元数据

> 本文件由 EMC ModKit 生成，可自由修改。构建失败时日志会保存在 .emcmodkit/last-build.log。

`提示`：命令行构建时可加 `--offline` 使用本地依赖缓存。
