package cn.net.rjnetwork.qixiaozhu.spi.ipblock;

import cn.net.rjnetwork.qixiaozhu.ipblock.IpBlockCheckResult;
import cn.net.rjnetwork.qixiaozhu.ipblock.IpBlockRuleInfo;

import java.util.List;
import java.util.Map;

/**
 * Public IP black/white list query contract.
 *
 * <p>The host maintains IP block rules (table-backed, with a legacy dict-JSON
 * migration path) and enforces them on the request path. Plugins that need to
 * explain "why was this client rejected" or render the same verdict read it
 * through this contract instead of re-querying the rule table.</p>
 */
public interface IpBlockProvider {

    /**
     * Check one client IP against the active rules.
     *
     * @param ip client IP (IPv4; CIDR rules are supported by the host matcher)
     * @return check result; {@code blocked}/{@code whitelisted} are
     *         {@code null}-safe booleans, {@code rule} is the matched rule or
     *         {@code null}
     */
    IpBlockCheckResult checkIp(String ip);

    /**
     * Convenience verdict: whether the IP is currently blocked.
     *
     * @param ip client IP
     * @return {@code true} when a black rule matches and no white rule does
     */
    default boolean isBlocked(String ip) {
        IpBlockCheckResult result = checkIp(ip);
        return result != null && Boolean.TRUE.equals(result.getBlocked());
    }

    /**
     * Convenience verdict: whether the IP is whitelisted.
     *
     * @param ip client IP
     * @return {@code true} when a white rule matches
     */
    default boolean isWhitelisted(String ip) {
        IpBlockCheckResult result = checkIp(ip);
        return result != null && Boolean.TRUE.equals(result.getWhitelisted());
    }

    /**
     * Paged rule listing.
     *
     * @param page     1-based page
     * @param pageSize page size
     * @param ip       optional ip fragment filter
     * @param type     optional type filter ({@code black}/{@code white})
     * @param status   optional status filter
     *                 ({@code active}/{@code disabled}/{@code expired})
     * @return map with {@code list}/{@code total}/{@code page}/{@code pageSize},
     *         never {@code null}
     */
    Map<String, Object> getRules(Integer page, Integer pageSize, String ip, String type, String status);

    /**
     * Rule statistics snapshot.
     *
     * @return counts keyed by {@code totalRules}/{@code activeRules}/
     *         {@code blackRules}/{@code whiteRules}/{@code expiredRules}/
     *         {@code disabledRules}, never {@code null}
     */
    Map<String, Object> getStatistics();

    /**
     * All active rules as a flat list (unpaged), for in-memory matching.
     *
     * @return active rules, never {@code null}
     */
    default List<IpBlockRuleInfo> listActiveRules() {
        Object list = getRules(1, Integer.MAX_VALUE, null, null, "active").get("list");
        return list instanceof List<?> rules ? rules.stream()
                .filter(IpBlockRuleInfo.class::isInstance)
                .map(IpBlockRuleInfo.class::cast)
                .toList() : List.of();
    }
}
