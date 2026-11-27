package cn.net.rjnetwork.qixiaozhu.spi.sms;

import cn.net.rjnetwork.qixiaozhu.message.sms.SmsAppConfig;
import cn.net.rjnetwork.qixiaozhu.message.sms.SmsVendorType;

import java.util.List;

/**
 * Public SMS vendor configuration query contract.
 *
 * <p>Distinct from {@link SmsVendorProvider} (the plugin-side extension point
 * that <em>implements</em> a vendor): this contract lets plugins <em>read</em>
 * the SMS applications/vendors the host has already configured — which vendor
 * each app uses and its masked configuration — so a plugin can show "SMS is
 * provided by Aliyun via app X" or gate features on SMS availability without
 * its own SMS settings page.</p>
 *
 * <p>All credential material is masked by the host before it reaches this
 * contract; treat returned fields as display metadata.</p>
 */
public interface SmsConfigProvider {

    /**
     * All configured SMS applications (host {@code type = 3} app rows).
     *
     * @return SMS app configs with masked secrets, never {@code null}
     */
    List<SmsAppConfig> listSmsConfigs();

    /**
     * The SMS application currently marked as default.
     *
     * @return the default SMS app config, or {@code null} when none is marked
     */
    SmsAppConfig getDefaultSmsConfig();

    /**
     * Resolve one SMS application by its row id.
     *
     * @param id app row id
     * @return the config, or {@code null} when unknown
     */
    SmsAppConfig getSmsConfigById(Long id);

    /**
     * The vendor type of a configured SMS app, normalized to
     * {@link SmsVendorType} when recognized.
     *
     * @param config SMS app config (may be {@code null})
     * @return vendor type, or {@code null} when the manufacturer is unknown
     */
    default SmsVendorType vendorTypeOf(SmsAppConfig config) {
        return config == null ? null : SmsVendorType.getByCode(config.getManufacturer());
    }

    /**
     * Whether at least one usable SMS application exists (status ok and not
     * deleted, per host semantics).
     *
     * @return {@code true} when SMS sending is configured
     */
    default boolean isSmsConfigured() {
        return listSmsConfigs().stream().anyMatch(c -> c != null);
    }
}
