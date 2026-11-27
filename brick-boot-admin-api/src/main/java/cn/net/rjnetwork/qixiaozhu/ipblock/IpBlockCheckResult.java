package cn.net.rjnetwork.qixiaozhu.ipblock;

import lombok.Data;

import java.io.Serializable;

/**
 * Public result of checking one client IP against the host block lists.
 *
 * <p>A whitelist hit wins over a blacklist hit: {@code blocked} is only
 * {@code true} when a black rule matched and no white rule did.</p>
 */
@Data
public class IpBlockCheckResult implements Serializable {

    private static final long serialVersionUID = 1L;

    private String ip;
    private Boolean blocked;
    private Boolean whitelisted;
    private IpBlockRuleInfo rule;
}
