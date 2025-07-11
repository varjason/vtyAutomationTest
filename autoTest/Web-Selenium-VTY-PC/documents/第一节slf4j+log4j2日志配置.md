1. 引用以下依赖jar包：  
      log4j2核心jar包：log4j-api，log4j-core  
      slf4j核心jar包：slf4j-api-1  
      slf4j与log4j2的桥接包：log4j-slf4j-impl，作用是使用slf4j的api，但是底层实现是基于log4j2

    ```
     <properties>
        <slf4j-version>1.7.25</slf4j-version>
        <log4j-version>2.11.1</log4j-version>
      </properties>
    ```
     
    ```
        <!--log4j2核心jar包 log4j-api,log4j-core-->
        <!-- https://mvnrepository.com/artifact/org.apache.logging.log4j/log4j-api -->
        <dependency>
          <groupId>org.apache.logging.log4j</groupId>
          <artifactId>log4j-api</artifactId>
          <version>${log4j-version}</version>
        </dependency>
        <!-- https://mvnrepository.com/artifact/org.apache.logging.log4j/log4j-core -->
        <dependency>
          <groupId>org.apache.logging.log4j</groupId>
          <artifactId>log4j-core</artifactId>
          <version>${log4j-version}</version>
        </dependency>
        <!--slf4j核心jar包: slf4j-api-->
        <!-- https://mvnrepository.com/artifact/org.slf4j/slf4j-api -->
        <dependency>
            <groupId>org.slf4j</groupId>
            <artifactId>slf4j-api</artifactId>
            <version>${slf4j-version}</version>
        </dependency>
        <!--slf4j与log4j2的桥接包log4j-slf4j-impl,作用是使用slf4j的api，但是底层实现是基于log4j2-->
        <dependency>
          <groupId>org.apache.logging.log4j</groupId>
          <artifactId>log4j-slf4j-impl</artifactId>
          <version>${log4j-version}</version>
        </dependency>
    ```
 2. 在src/main/resources下新建log4j2.xml，供系统识别加载
    ```
    <?xml version="1.0" encoding="UTF-8"?>
    <Configuration status="WARN" monitorInterval="30">
        <Properties>
            <!-- 配置参数 -->
            <Property name="LOG_HOME">logs</Property>
            <property name="PATTERN">%d{yyyy-MM-dd HH:mm:ss.SSS} [%t-%L] %-5level %C.%M - %m%n</property>
        </Properties>
        <Appenders>
            <Console name="Console" target="SYSTEM_OUT">
                <!-- 控制台只输出level及以上级别的信息(onMatch),其他的直接拒绝(onMismatch) -->
                <ThresholdFilter level="info" onMatch="ACCEPT" onMismatch="DENY"/>
                <PatternLayout pattern="${PATTERN}"/>
            </Console>
            <!-- 这个会打印出所有的info及以下级别的信息，每次大小超过size，
            则这size大小的日志会自动存入按年份-月份建立的文件夹下面，作为存档。清空demo.log,将最新的log输出到demo.log中，以此循环。 -->
            <RollingFile name="RollingFile" fileName="${LOG_HOME}/demo.log"
                         filePattern="${LOG_HOME}/$${date:yyyy-MM}/%d{yyyy-MM-dd}-demo-%i.log">
                <ThresholdFilter level="debug" onMatch="ACCEPT" onMismatch="DENY"/>
                <PatternLayout pattern="${PATTERN}" charset="UTF-8"/>
                <Policies>
                    <!-- 基于时间的滚动策略，interval属性用来指定多久滚动一次，默认是1 hour。 modulate=true用来调整时间：比如现在是早上3am，interval是4，那么第一次滚动是在4am，接着是8am，12am...而不是7am. -->
                    <!-- 关键点在于 filePattern后的日期格式，以及TimeBasedTriggeringPolicy的interval，
                    日期格式精确到哪一位，interval也精确到哪一个单位 -->
                    <!-- log4j2的按天分日志文件 : %d{yyyy-MM-dd}-%i.log-->
                    <!-- log4j2的按小时分日志文件 : %d{yyyy-MM-dd HH}-%i.log-->
                    <!-- log4j2的按分钟分日志文件 : %d{yyyy-MM-dd HH:mm}-%i.log-->
                    <!-- log4j2的按秒分日志文件 : %d{yyyy-MM-dd HH:mm:ss}-%i.log-->
                    <TimeBasedTriggeringPolicy interval="1" modulate="true"/>
                    <!-- SizeBasedTriggeringPolicy:Policies子节点， 基于指定文件大小的滚动策略，size属性用来定义每个日志文件的大小. -->
                    <SizeBasedTriggeringPolicy size="5 MB" />
                </Policies>
                <!--设置生成的最多文件数-->
                <DefaultRolloverStrategy max="20"/>
            </RollingFile>
        </Appenders>
        <Loggers>
            <!--指定日志输出的最低级别以及输出到哪些Appender-->
            <root level="debug">
                <appender-ref ref="Console"/>
                <appender-ref ref="RollingFile"/>
            </root>
        </Loggers>
    </Configuration>
    ```
   + log4j2.xml文件配置讲解
        + log4j2与log4j的配置文件的支持有所不同。log4j通常使用propertie配置文件，log4j2对properties的配置支持不是很好，通常使用xml文件或json文件。这里主要是对xml格式进行讲解。
        + 文件大致结构
        ```
        <?xml version="1.0" encoding="UTF-8"?>
        <Configuration>
          <Properties>
            <property name="parm1">value1</property>
            <property name="parm2">value2</property>
          </Properties>
          <filter  ... />
          <Appenders>
            <appender ... >
              <filter  ... />
            </appender>
            ...
          </Appenders>
          <Loggers>
            <Logger name="name1">
              <filter  ... />
            </Logger>
            ...
            <Root level="level">
              <AppenderRef ref="name"/>
            </Root>
          </Loggers>
        </Configuration>
        ```
       + Configuration： 根节点  
         + 属性
           + status:日志级别trace、debug、info、warn、error、fatal
           + monitorInterval：每隔多少秒重新读取配置文件，可以在不重启应用的情况下修改配置文件
         + 子节点
             + Properties：属性（可选），定义常量，便于引用
             + Appenders：用于定义日志输出的位置，通常包括Console（控制台），File（文件）,RollingFile（可指定当文件大小达到某个值时时文件的配置）。
                RollingFile中常用的配置：
                + fileName 指定当前日志文件的位置和文件名称
                + filePattern 指定当发生Rolling时，文件的转移和重命名规则
                + SizeBasedTriggeringPolicy 指定当文件大小大于size指定的值时，触发Rolling
                + DefaultRolloverStrategy 指定最多保存的文件个数
                + TimeBasedTriggeringPolicy 这个配置需要和filePattern结合使用，注意filePattern中配置的文件重命名规则是${FILE_NAME}-%d{yyyy-MM-dd HH-mm}-%i，最小的时间粒度是mm，即分钟
                TimeBasedTriggeringPolicy指定的size是1，结合起来就是每1分钟生成一个新文件。如果改成%d{yyyy-MM-dd HH}，最小粒度为小时，则每一个小时生成一个文件
             + Loggers：日志器，包含自定义日志器Logger和根日志器Root日志，每个logger可以指定一个level（TRACE, DEBUG, INFO, WARN, ERROR, ALL or OFF），不指定时level默认为ERROR，多个Logger根据name属性区分
        + PatternLayout：控制台或文件输出源（Console、File、RollingRandomAccessFile）都必须包含一个PatternLayout节点，用于指定输出文件的格式（如 日志输出的时间 文件 方法 行数 等格式），例如 pattern=”%d{yyyy-MM-dd HH:mm:ss.SSS} [%t-%L] %-5level %C.%M - %m%n”
        + 转换模式  
%m 输出代码中指定的消息  
%p 输出优先级，即DEBUG,INFO,WARN,ERROR,FATAL  
%r 输出自应用启动到输出该log信息耗费的毫秒数  
%t 输出产生该日志事件的线程名  
%n 输出一个回车换行符，Windows平台为“\r\n”，Unix平台为“\n”  
%d 输出日志时间点的日期或时间，默认格式为ISO8601，也可以在其后指定格式  
如：%d{dd MMM yyyy HH:mm:ss,SSS}，输出类似：02 Nov 2012 14:34:02,781
%l 输出日志事件的发生位置，包括类目名、发生的线程，以及在代码中的行数
如：Testlog.main(TestLog.java:10)  
%F 输出日志消息产生时所在的文件名称  
%L 输出代码中的行号  
%C 输出所在类的全名
%M 输出执行方法 
%x 输出和当前线程相关联的NDC(嵌套诊断环境),像java servlets多客户多线程的应用中  
%% 输出一个"%"字符  

 3. 以Slf4j注解形式，使用log
    1. 引用依赖Lombok jar包，此处的lombok版本为1.18.4
    ```
     <!-- https://mvnrepository.com/artifact/org.projectlombok/lombok -->
    <dependency>
      <groupId>org.projectlombok</groupId>
      <artifactId>lombok</artifactId>
      <version>${lombok-version}</version>
      <scope>provided</scope>
    </dependency>
    ```
    2. java类上加入slf4j注解,log已被定义，无需自定义，直接使用即可，例如：
    ```
    @Slf4j
    public class DriverBaseTest {
        ...
        log.info("success")
    }
    ```
    3. 生成的日志文件如下  
    ![日志文件图1-1](https://note.youdao.com/yws/public/resource/44404251232cfcc86e1386eac63dcba8/xmlnote/448109147F7C42D9B790713489BACD30/3757)
    
+ 参考文档
    + [log4j2官网](https://logging.apache.org/log4j/2.x/)
    + [slf4j与log4j、log4j2](https://blog.csdn.net/HarderXin/article/details/80422903) 
    + [log4j2.xml配置文件解析](https://www.cnblogs.com/wdai-zm-zyq/p/8204155.html)
    + [log4j转换模式](https://blog.csdn.net/why_still_confused/article/details/79116565)
<div style="width:300px;heidht:300px;float:right;color:#ADADAD;margin-left:65%;">
    <p>作者：kingsvey</p>
    <p>邮箱：kingsvey@kunpeng.family</p>
    <p>日期：2025/04//25</p>
</div>