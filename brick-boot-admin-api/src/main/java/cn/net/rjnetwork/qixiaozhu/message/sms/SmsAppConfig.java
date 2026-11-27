package cn.net.rjnetwork.qixiaozhu.message.sms;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * Public SMS application/vendor configuration snapshot used by plugins.
 *
 * <p>Projection of the host {@code qixiaozhu_app_info} rows with
 * {@code type = 3} (SMS). Credential fields are never exposed in clear text:
 * the host returns masked values for secret columns, and plugins must treat
 * every field here as display metadata, not usable credentials.</p>
 */
@Data
public class SmsAppConfig implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String appName;
    private String appId;
    private String appVersion;
    private String subType;
    private String platform;
    private String platformAccount;
    /** Vendor code, aligned with {@link SmsVendorType#getCode()} when recognized. */
    private String manufacturer;
    private String status;
    private Integer defaulted;
    private Date createTime;
    private Date updateTime;
}
