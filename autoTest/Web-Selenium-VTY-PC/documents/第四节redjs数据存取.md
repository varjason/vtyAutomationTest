+ **redis介绍**  
   redis是一个key-value数据库，支持的value存储类型非常多，如字符串、链表、集合、有序集合和哈希。redis性能极高，读写速度快，可大大的提高运行效率。

+ **安装**
    1. windows上安装  
    [下载地址](https://github.com/MSOpenTech/redis/releases) 这里下载 Redis-x64-3.2.100.zip，解压到D盘
    ![redis安装图1-1](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/3B103DD5251648478F14E0F454608CA3/4136)
    
    启动服务方法一：  
    直接双击执行redis-server.exe即可启动服务端，默认端口为6379。成功启动服务后双击redis-cli.exe即可启动客户端。
    ![redis-server启动图1-2](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/9001346EAC9142DEA6EB01CDED12B8BF/4149)
    ![redis-cli启动图1-3](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/BE18F7E46F354C58BA9B69E564D0C8C7/4163)
    
    方法二：  
    &emsp;&emsp;将redis安装目录加入到环境变量中，
    直接在cmd中输入redis-server启动服务端，启动完成后可另开一个cmd窗口，输入redis-cli即可启动客户端。   
    `redis-server --port 9999`  &emsp;&emsp;--port 指定端口  
    `redis-cli -h 127.0.0.1 -p 9999`  &emsp;-h 指定主机，-p 指定端口  
    ![redis-server启动图1-4](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/7D8E7C60E94543E49D99AE9AEAFECC6C/4176)  
    `set key v1` 设置键值对  
    `get key`    取出键值对  
    ![redis-cli启动图1-5](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/37BE6B15E095481DB0ED4C73729F085C/4178)    

    设置redis客户端密码连接，修改配置文件redis.windows.conf中的requirepass  
    ![redis密码设置图1-6](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/06609871ACEB4C078955604D206503ED/4317)  
    redis-server启动带上配置文件  
    `D:\Redis-x64-3.2.100>redis-server redis.windows.conf`  
    redis-cli启动需输入auth "设置的密码"  
    ![redis-cli密码启动1-7](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/341E66E6C47947CDBDE043A6A8340991/4327)  
    2. linux上安装
    ```
    wget http://download.redis.io/releases/redis-2.8.17.tar.gz
    tar xzf redis-2.8.17.tar.gz
    cd redis-2.8.17
    make
    ```
    make执行完后，redis-server和redis-cli位于安装目录src下，我的安装在/root/redis-2.8.17/src下，配置文件redis.conf在/root/redis-2.8.17下  
    启动redis服务端 指定端口：  
   `cd /root/redis-2.8.17/src`  
   `./redis-server --port 7777`  ![redis-server启动图1-8](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/3C0968D465C544D2B435CD5E0DB475B9/4234)  
   启动redis客户端，指定主机和端口：   
   `./redis-cli -h 192.168.137.100 -p 7777`  
   ![redis-cli启动图1-9](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/5E03D55E4DAA49319037CD6044DB9900/4236)
   
   redis设置客户端连接密码： 修改/root/redis-2.8.17/redis.conf文件，设置requirepass  
   ![redis修改密码图1-10](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/49BE11E55E2A47058331D921D18ED7E4/4276)  
   带配置文件启动redis服务端
   `[root@localhost src]# ./redis-server ../redis.conf`  
   启动redis客户端，此时需要输入auth "设置的密码"  
   ![redis-cli启动图1-11](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/C5473A9374FF4F5EA8433FB8A5EB296F/4336)
   
+ **使用JedisPool连接redis服务器**  
   + jedis依赖  
   java连接redis服务器采用客户端jedis来连接，这里导入的jedis jar包版本为3.0.1

    ```
    <dependency>
          <groupId>redis.clients</groupId>
          <artifactId>jedis</artifactId>
          <version>${jedis-version}</version>
    </dependency>
    ```
   + 创建JedisPool  
     这里区分了需要密码连接与无需密码连接两种方式。如果redis服务器设置了密码认证，则需要在config.properties文件中配置redis.password为指定密码，否则可不配置redis.password或其值为空。具体的redis连接信息设置以及JedisPool配置均在config.properties文件中，如图：
   ![](https://note.youdao.com/yws/public/resource/2282fde1188ef7084bf41543ca8a2bd4/xmlnote/F42ABAC9E41547E6B6EFFEE2BA5B2CE6/6297)  
   创建JedisPool的代码如下：
        ```
        // 创建JedisPool
            public JedisPool createJedisPool(){
                try {
                    if(this.redisPassword.equals( "" ) || this.redisPassword == null){
                        // 无需密码连接
                        jedisPool = new JedisPool( jedisPoolConfig, redisIp, redisPort , BaseConstant.THREE_THOUSANG);
                    }else{
                        // 需要密码连接
                        jedisPool = new JedisPool( jedisPoolConfig, redisIp, redisPort , BaseConstant.TEN_THOUSANG, redisPassword);
                    }
                }catch (Exception e){
                    e.printStackTrace();
                    log.info("创建JedisPool失败");
                }
                return jedisPool;
            }
        ```
   + 获得jedis对象  
   通过jedisPool.getResource()可获得jedis对象，但这样获取的jedis不是线程安全的，需要通过ThreadLocal转化为线程安全的对象。setJedisThread在当前线程绑定jedis对象，getJedis获取当前线程绑定的jedis对象，代码如下：
        ```
        public void setJedisThread(){
                try {
                    jedisThreadLocalUtil.setThreadValue( threadJedis, jedisPool.getResource());
                    log.info("成功连接到redis服务器");
                }catch (Exception e){
                    e.printStackTrace();
                    log.info("连接redis服务器失败");
                }
            }
        
        // 获得jedis
        public Jedis getJedis() {
            return jedisThreadLocalUtil.getThreadValue( threadJedis );
        }
        ```
   + 归还jedis对象  
   使用jedis.close()方法归还jedis对象，代码如下：
        ```
        // 归还jedis对象
        public void returnJedis(){
            setJedis(getJedis());
            if (jedis != null && jedisPool != null){
                jedis.close();
                log.info("成功归还jedis对象");
                threadJedis.remove();
            }
        }
        ```
    详细代码请参考src/main/java/com/vty/base/JedisBase.java文件  
    
   + jedis使用   
   &emsp;&emsp;在实际的项目中，我们可以把常用的一些数据保存在redis中，需要用时再从redis中获取，加快数据获取速度，提高程序运行效率。  
   `jedis.set("key","value") 将字符串值value关联到key`  
   `jedis.get("key") 根据key获取对应的value值`  
   更多jedis使用可参考[使用Jedis操作redis](https://www.cnblogs.com/relucent/p/4203190.html)
   
+ 参考文档  
   + [java中使用Jedis操作Redis实例](https://blog.csdn.net/lovelichao12/article/details/75333035)
   + [使用Jedis操作redis](https://www.cnblogs.com/relucent/p/4203190.html)

<div style="width:300px;heidht:300px;float:right;color:#ADADAD;margin-left:65%;">
    <p>作者：kingsvey</p>
    <p>邮箱：kingsvey@kunpeng.family</p>
    <p>日期：2025/04//26</p>
</div>