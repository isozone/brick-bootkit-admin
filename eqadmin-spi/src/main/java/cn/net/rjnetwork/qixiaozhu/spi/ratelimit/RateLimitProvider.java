package cn.net.rjnetwork.qixiaozhu.spi.ratelimit;

/**
 * Public rate-limiting contract.
 *
 * <p>Hosts implement this on top of their distributed limiter (Redis counter with
 * window TTL) so plugins get one shared budget across instances and restarts.
 * Plugins historically shipped in-process limiters per plugin
 * ({@code SimpleRateLimiter}, {@code CrmSmsRateLimiter}, {@code HubRateLimiter},
 * {@code RateLimitManager}), which silently multiplied the allowed quota by the
 * instance count and kept an entry per caller key forever.</p>
 *
 * <p>Semantics: the counter is incremented on every call that is allowed, the
 * window is fixed (not sliding), and a Redis failure fails <em>open</em> — one
 * cache hiccup must not turn every protected endpoint into a 429. A blank key
 * cannot be attributed, so it is allowed rather than blocked.</p>
 *
 * <p>Implementations must be thread-safe.</p>
 */
public interface RateLimitProvider {

    /**
     * Consume one unit of quota for the given dimension.
     *
     * @param key           limit dimension, e.g. {@code "clue:1.2.3.4"} or {@code "sms:13800000000"}
     * @param maxRequests   allowed calls per window; zero or less disables the limit
     * @param windowSeconds window length in seconds; zero or less falls back to the host default
     * @return {@code true} when the call is within quota
     */
    boolean tryAcquire(String key, int maxRequests, long windowSeconds);

    /**
     * Consume one unit of quota using the host's default limit and window.
     *
     * @param key limit dimension
     * @return {@code true} when the call is within quota
     */
    boolean tryAcquire(String key);
}
