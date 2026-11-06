package cn.net.rjnetwork.qixiaozhu.spi.wxmp;

/**
 * 微信公众号推送的业务订阅契约。
 *
 * <p>为什么是这个形状而不是 Spring 事件：插件跑在 bootkits 起的独立子上下文里，与宿主上下文
 * 没有 parent 关系，宿主 {@code publishEvent} 插件收不到（框架源码里既无 {@code setParent}
 * 也无事件转发）。所以 {@code @Autowired List<XxxListener>} 那类"宿主收集插件实现"的写法
 * 在这套框架上是死路——插件 bean 从不出现在宿主的 beanFactory 里。</p>
 *
 * <p>可用的只有反向登记：插件启动时拿宿主 bean 把自己注册进来，宿主收到推送后遍历登记表广播。
 * 现网先例见插件 {@code CmsHostTaskRegistrar}（插件用 {@code PluginContextHolder} 反射调宿主
 * {@code TasksManager.addTask}）。宿主侧的登记表是
 * {@code cn.net.rjnetwork.qixiaozhu.wxmp.broadcast.WxMpPushBroadcaster}。</p>
 *
 * <p>回调在微信推送线程上同步执行，实现方必须自己保证不抛异常、不长阻塞：
 * 微信只等 5 秒，超时即重推。要干重活就自己丢进线程池。</p>
 */
public interface WxMpPushListener {

    /**
     * 日志里认得出是谁家的监听器即可，默认用类名。
     */
    default String listenerName() {
        return getClass().getSimpleName();
    }

    /**
     * @param event 一条验签通过的推送；同一条推送重复投递由留痕表的唯一键挡住，这里只会收到一次
     */
    void onWxMpPush(WxMpPushEvent event);
}
