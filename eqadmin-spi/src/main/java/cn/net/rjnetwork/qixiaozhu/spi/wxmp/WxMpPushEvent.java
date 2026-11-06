package cn.net.rjnetwork.qixiaozhu.spi.wxmp;

import java.util.Date;

/**
 * 一次已经验签通过的微信公众号推送（消息或事件）。
 *
 * <p>字段全部来自留痕表 {@code qixiaozhu_wxmp_push_log} 的同一行，所以插件拿到的东西
 * 和运营在后台「最近推送」里看到的是同一件事，不存在"广播里多给了几个敏感字段"。</p>
 *
 * <p>只有验签通过的推送才会广播：签名不通过的正文是攻击者可控文本，
 * 把它交给业务插件等于把一条免鉴权入口接到业务库上。</p>
 */
public class WxMpPushEvent {

    private long pushLogId;
    private Long configId;
    private String cfgParam;
    /** 正文 ToUserName：公众号原始 ID，多公众号时用它复核是不是自己那个号。 */
    private String toUserName;
    /** 粉丝 openid，不是凭据，只是接收人标识。 */
    private String openid;
    /** text / image / event / … */
    private String msgType;
    /** 事件名：subscribe / unsubscribe / SCAN / click / … */
    private String event;
    /**
     * 事件参数。扫码关注场景里它是 {@code qrscene_<scene_str>}（带前缀）或已关注用户的
     * {@code <scene_str>}，业务侧据此把 openid 和它自己的用户对上。
     */
    private String eventKey;
    private Date occurredAt;

    public boolean isEvent(String name) {
        return event != null && event.equalsIgnoreCase(name);
    }

    public long getPushLogId() {
        return pushLogId;
    }

    public WxMpPushEvent setPushLogId(long pushLogId) {
        this.pushLogId = pushLogId;
        return this;
    }

    public Long getConfigId() {
        return configId;
    }

    public WxMpPushEvent setConfigId(Long configId) {
        this.configId = configId;
        return this;
    }

    public String getCfgParam() {
        return cfgParam;
    }

    public WxMpPushEvent setCfgParam(String cfgParam) {
        this.cfgParam = cfgParam;
        return this;
    }

    public String getToUserName() {
        return toUserName;
    }

    public WxMpPushEvent setToUserName(String toUserName) {
        this.toUserName = toUserName;
        return this;
    }

    public String getOpenid() {
        return openid;
    }

    public WxMpPushEvent setOpenid(String openid) {
        this.openid = openid;
        return this;
    }

    public String getMsgType() {
        return msgType;
    }

    public WxMpPushEvent setMsgType(String msgType) {
        this.msgType = msgType;
        return this;
    }

    public String getEvent() {
        return event;
    }

    public WxMpPushEvent setEvent(String event) {
        this.event = event;
        return this;
    }

    public String getEventKey() {
        return eventKey;
    }

    public WxMpPushEvent setEventKey(String eventKey) {
        this.eventKey = eventKey;
        return this;
    }

    public Date getOccurredAt() {
        return occurredAt;
    }

    public WxMpPushEvent setOccurredAt(Date occurredAt) {
        this.occurredAt = occurredAt;
        return this;
    }
}
