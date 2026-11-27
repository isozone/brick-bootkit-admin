package cn.net.rjnetwork.qixiaozhu.spi.storage;

import cn.net.rjnetwork.qixiaozhu.storage.model.StoragePlatformConfigSpec;

import java.util.List;

/**
 * Public storage/attachment configuration query contract.
 *
 * <p>Distinct from {@link StoragePlatformProvider} (the plugin-side extension
 * point that <em>adds</em> a platform): this contract lets plugins <em>read</em>
 * the platforms the host has already configured — which one is the default,
 * which are enabled, and their non-destructive configuration snapshot — so a
 * plugin can offer "store to the same place the host uses" without its own
 * OSS settings page.</p>
 *
 * <p>Credential fields in the returned specs may be masked by the host; treat
 * them as display metadata, not usable secrets.</p>
 */
public interface StorageConfigProvider {

    /**
     * All configured storage platforms.
     *
     * @return platform configs, never {@code null}
     */
    List<StoragePlatformConfigSpec> listConfigs();

    /**
     * Only the enabled platforms.
     *
     * @return enabled platform configs, never {@code null}
     */
    default List<StoragePlatformConfigSpec> listEnabledConfigs() {
        return listConfigs().stream()
                .filter(c -> c != null && Boolean.TRUE.equals(c.getEnabled()))
                .toList();
    }

    /**
     * The platform currently marked as default.
     *
     * @return the default config, or {@code null} when none is marked
     */
    StoragePlatformConfigSpec getDefaultConfig();

    /**
     * Resolve one platform by its platform name.
     *
     * @param platformName platform name
     * @return the config, or {@code null} when unknown
     */
    StoragePlatformConfigSpec getConfigByPlatform(String platformName);

    /**
     * Convenience: the platform type code of the default platform
     * (e.g. {@code aliyun-oss}), or {@code null} when no default exists.
     *
     * @return platform type code
     */
    default String getDefaultPlatformType() {
        StoragePlatformConfigSpec config = getDefaultConfig();
        return config == null ? null : config.getPlatformType();
    }
}
