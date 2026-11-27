package cn.net.rjnetwork.qixiaozhu.spi.order;

import cn.net.rjnetwork.qixiaozhu.order.OrderInfo;

import java.util.Date;
import java.util.List;

/**
 * Public order-ledger query contract.
 *
 * <p>{@code qixiaozhu_order_info} is the host's single payment ledger shared
 * by all plugins. This contract exposes read-only lookups so a plugin can
 * reconcile "did my business order get paid / delivered" without touching
 * host-internal services, MyBatis-Plus entities or tenant-scoped reads that
 * would silently return empty off the request thread.</p>
 */
public interface OrderProvider {

    /**
     * Read one order by its ledger uuid (also the merchant order number sent
     * to the pay platform).
     *
     * @param orderUuid order uuid
     * @return the order, or {@code null} when unknown
     */
    OrderInfo findByUuid(String orderUuid);

    /**
     * Read one order by business identity (source code + business order no).
     *
     * <p>This is the key a plugin actually holds: it knows its own order
     * number, while the ledger uuid may never have been persisted on its
     * side.</p>
     *
     * @param sourceCode plugin/source code that owns the order
     * @param orderNs    business order number within that source
     * @return the order, or {@code null} when the business order never
     *         initiated payment
     */
    OrderInfo findByBusiness(String sourceCode, String orderNs);

    /**
     * Paid orders of one source since a timestamp, oldest first.
     *
     * <p>Only {@code payStatus = paid} rows are returned; "pending" sets are
     * unbounded and each plugin defines them differently, so they are not
     * exposed here.</p>
     *
     * @param sourceCode source code; must be non-blank — the host ledger
     *                   forbids cross-source scans so one plugin cannot read
     *                   another plugin's payment flow
     * @param paidSince  only orders paid at/after this time; {@code null}
     *                   means no lower bound
     * @param limit      batch cap; implementations clamp it
     * @return paid orders, never {@code null}
     */
    List<OrderInfo> listPaidSince(String sourceCode, Date paidSince, int limit);

    /**
     * Orders awaiting delivery confirmation (delivery requested but not yet
     * acknowledged by the pay platform), oldest paid first.
     *
     * <p>Only virtual-pay channels have a "report delivery to platform" step;
     * other channels return an empty list.</p>
     *
     * @param paidSince only orders paid at/after this time; pass a recent
     *                  bound — the platform's last deadline is ~24h and older
     *                  orders can only be rescued manually
     * @param limit     batch cap; implementations clamp it
     * @return pending-delivery orders, never {@code null}
     */
    List<OrderInfo> listPendingDeliveries(Date paidSince, int limit);
}
