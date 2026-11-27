package cn.net.rjnetwork.qixiaozhu.ipblock;

import lombok.Data;

import java.io.Serializable;

/**
 * Public IP black/white list rule snapshot used by plugins.
 *
 * <p>{@code type} is {@code black} or {@code white}; {@code status} is
 * {@code active}/{@code disabled}/{@code expired}. Time fields are
 * {@code yyyy-MM-dd HH:mm:ss} strings, matching the host admin surface.</p>
 */
@Data
public class IpBlockRuleInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String ip;
    private String type;
    private String status;
    private String startTime;
    private String endTime;
    private String reason;
    private String createTime;
    private String updateTime;
}
