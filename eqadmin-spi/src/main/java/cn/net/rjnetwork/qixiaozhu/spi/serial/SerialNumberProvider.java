package cn.net.rjnetwork.qixiaozhu.spi.serial;

/**
 * Public business-number generator contract.
 *
 * <p>Hosts implement this on a distributed counter (Redis {@code INCR} plus a
 * per-period key) so numbers stay unique across instances, restarts and plugin
 * reloads. Plugin-local generators could not make that promise: an
 * {@code AtomicInteger} per process produced the same
 * {@code PREFIX20261011 000001} on every instance, and the ones that papered
 * over it with a random suffix ended up with numbers nobody could sort or read.</p>
 *
 * <p>Shape of a number: {@code prefix + date + zero-padded sequence}, sequence
 * restarting at 1 for each period. If the sequence exceeds the configured width
 * the value simply grows a digit — uniqueness is preserved, alignment is not.</p>
 *
 * <p>Implementations must be thread-safe and must fail loudly when the backing
 * store is unavailable; silently reusing a number is worse than a 500.</p>
 */
public interface SerialNumberProvider {

    /**
     * Next number in the default daily period: {@code prefix + yyyyMMdd + 6 digits}.
     *
     * @param prefix business prefix, e.g. {@code "SO"}
     */
    String next(String prefix);

    /**
     * Next number with an explicit period and width.
     *
     * @param prefix     business prefix
     * @param dateFormat {@code yyyyMMdd} for a daily counter, {@code yyyyMMddHHmmss}
     *                   for a per-second one; must be a valid {@code DateTimeFormatter} pattern
     * @param width      zero-padded width of the sequence, clamped to 1..12
     */
    String next(String prefix, String dateFormat, int width);
}
