## 修复顽鹿登录成功后无法同步的问题

如果账号密码正确，点击同步仍提示「顽鹿认证失效：HTTP 403」，请升级到 **Android v1.1.1**。

本版统一了顽鹿登录和活动查询的服务地址，修复了登录成功后刷新、读取活动列表时令牌被拒绝的问题。已通过真实账号验证，首页和完整列表均可获取最新骑行记录。捷安特上传流程未变。

## 安装与升级

1. 在下方 **Assets** 下载 `OnelapToGiant-v1.1.1-release.apk`，支持 Android 8.0 及以上版本。
2. 已安装本仓库旧版的用户可直接覆盖安装，无需卸载。上一个 v1.1.0 Release 的 APK 内部版本为 1.0.0，显示该版本的用户也可直接升级。
3. 安装后打开应用，手动同步一次，确认最新骑行记录已读取。

[查看完整变更](https://github.com/DreamMryang/synchronizeTheRecordingOfOnelapToGiant/compare/android-v1.1.0...android-v1.1.1)

**APK SHA-256**

`2741de4045089d99196afd2c52ae7c9b6ea399347ca1e8190b2424e462618c0c`
