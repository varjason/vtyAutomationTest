+ **testng多线程实现**  
    + 通过在suite标签中使用sparallel 属性来让测试方法运行在不同的线程中，thread-count属性控制线程数量。  
如：`<suite name="All Test Suite"  parallel="tests" thread-count="2" >`  
    + parallel可取的值：tests，classes，methods，instances。  
       + parallel="tests"  
       属于单个<test>标签下的方法运行在同一线程中，不同<test>线程不同。
       + parallel="classes"  
       同一个类中的方法运行在同一的线程中，不同类线程不同
       + parallel="methods"  
       每个方法均运行在不同线程中，相互依赖的方法除外。相互依赖的方法会根据其执行顺序运行在同一线程中。
       +  parallel="instances"  
       相同实例运行在同一线程中，不同实例运行在不同线程中

+ **为何使用ThreadLocal**  
    + selenium webdriver是线程不安全的。在testng中启用多线程并发测试初始化多个driver时,如果不保证线程安全，多个driver在运行时会相互干扰甚至死掉。而ThreadLocal可以很好的解决线程安全问题，在不同线程中使用对应线程的driver,此时driver是线程安全的，在多线程并发时相互独立，互不影响。

+ **ThreadLocal的介绍及使用**
    + 介绍  
    ThreadLocal 是线程的局部变量，是每一个线程所单独持有的，其他线程不能对其进行访问，通常是类中的 private static 字段。当使用ThreadLocal维护变量时，为每一个使用该变量的线程提供一个独立的变量副本，即每个线程内部都会有一个该变量，使用的都是自己从内存中拷贝过来的变量的副本，这样就不存在线程安全问题，也不会影响程序的执行性能。
    + 使用  
       + ThreadLocal的泛型变量的声明如下：  
        ``` 
        private static ThreadLocal<WebDriver> ThreadDriver = new ThreadLocal<WebDriver>() ;
        ```  
       + set()方法实现线程绑定，get()方法获取绑定的值,例如：ThreadDriver.set(driver)为当前线程绑定一个driver, ThreadDriver.get()获取当前线程绑定的driver。
 + **框架中对ThreadLocal方法的封装及使用**    
    + 介绍
        + 由于框架中涉及到的driver,jedis,browseName 等对象均需要使用ThreadLocal使其变得线程安全，而ThreadLocal是泛型的，可自定义一个泛型类，封装ThreadLocal的set()和get()方法，提高代码的复用性。  
     + 封装  
       src/main/java/com/vty/utils/ThreadLocalUtil.java：
        ```
        public class ThreadLocalUtil<T> {
        // 设置当前线程变量
        public void setThreadValue(ThreadLocal<T> threadLocal, T value){
            if (threadLocal.get() == null ){
                threadLocal.set( value );
            }
        }
    
        // 获得当前线程变量的值
        public T getThreadValue(ThreadLocal<T> threadLocal){
            return threadLocal.get();
         }
        }
       ```
      + 使用  
      以获取线程安全的driver为例,首先实例化一个参数类型为WebDriver的ThreadLocalUtil对象,然后实例化一个参数类型为WebDriver的ThreadLocal对象，其次调用ThreadLocalUtil对象的 setThreadValue()方法绑定driver,最后使用getThreadValue()方法获取driver。部分代码如下：  
           ```
           // 实例化ThreadLocalUtil对象
           private static ThreadLocalUtil<WebDriver> driverThreadLocalUtil = new ThreadLocalUtil<WebDriver>();
           // 实例化ThreadLocal对象
           private static ThreadLocal<WebDriver> threadDriver = new ThreadLocal<WebDriver>();
           // 绑定driver
           driverThreadLocalUtil.setThreadValue( threadDriver, new ChromeDriver() );
           // 获取driver
           driverThreadLocalUtil.getThreadValue( threadDriver );
           
           ```

+ 参考文档  
   + [TestNG的并行](https://www.jianshu.com/p/034b90b10d60)
   + [多线程中的ThreadLocal详解](https://blog.csdn.net/woshiluoye9/article/details/72544764)
<div style="width:300px;heidht:300px;float:right;color:#ADADAD;margin-left:65%;">
    <p>作者：kingsvey</p>
    <p>邮箱：kingsvey@kunpeng.family</p>
    <p>日期：2025/04//25</p>
</div>
       





 