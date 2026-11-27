package cn.net.rjnetwork.qixiaozhu.organization;

import lombok.Data;

import java.io.Serializable;

/**
 * Public organization lifecycle decision snapshot.
 *
 * <p>{@code denyReason} is {@code null} when the organization is allowed;
 * otherwise it carries the operator-facing message (disabled or expired).
 * {@code quotaDenyReason} follows the same convention for the seat quota.</p>
 */
@Data
public class OrganizationLifecycleStatus implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long companyId;
    private String status;
    private String denyReason;
    private String quotaDenyReason;
    private long accountCount;
    private Integer maxAccountCount;
}
