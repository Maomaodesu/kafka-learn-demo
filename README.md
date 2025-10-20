# 小老板

>社交支付项目（small-boss）

模块信息
```text
sb-gateway:9620
    该模块为项目功能统一访问入口，并对接口做统一的认证拦截、接口限流、IP记录等功能
sb-user:9621
    该模块为项目提供用户相关功能，如用户管理、登录/注册/退出、消息中心并对各个服务提
    供用户信息等功能
sb-merchant:9622
    该模块为项目提供商户相关功能，如开通商户、商户管理后台、商品、订单等一系列的功能
sb-other:9623
    该模块为项目提供基础功能，如IP记录、文件上传、图片解析等功能
sb-order:9624
    该模块为项目提供订单相关功能，如用户下单、支付宝回调等
sb-community:9625
    该模块为项目提供社交相关功能，如用户发帖、点赞、评论、MQ推拉消息等
sb-community:9640
    该模块为项目的监控系统，主要就是针对系统中的各个服务运行状态做监控作用
```

启动步骤：

1、修改 config 模块下的 [application-main.yml](sb-base%2Fsb-base-config%2Fsrc%2Fmain%2Fresources%2Fapplication-main.yml) 对应的配置文件将其配置为自己的环境

2、修改 CallbackUrlConstants 文件中 HOST 和 WEB_HOST 的请求地址


项目详细文档请访问 doc 文件