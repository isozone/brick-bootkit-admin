package cn.net.rjnetwork.qixiaozhu.spi.organization;

import cn.net.rjnetwork.qixiaozhu.organization.OrganizationInfo;
import cn.net.rjnetwork.qixiaozhu.organization.OrganizationLifecycleStatus;

import java.util.List;

/**
 * Public organization lifecycle/query contract.
 *
 * <p>Organizations (the {@code qixiaozhu_company} tree) carry the tenant
 * lifecycle the host enforces at login and on every request: disabled
 * ({@code lock}) or expired organizations are denied entry, and each
 * organization may cap its account seats. Plugins that scope data by tenant
 * or render org pickers read through this contract rather than copying the
 * status literals.</p>
 */
public interface OrganizationProvider {

    /**
     * Resolve one organization by id.
     *
     * @param id organization id
     * @return the organization, or {@code null} when not found
     */
    OrganizationInfo getById(Long id);

    /**
     * List organizations, optionally filtered by parent.
     *
     * @param parentId parent organization id; {@code null} lists roots
     * @return organizations, never {@code null}
     */
    List<OrganizationInfo> listByParent(Long parentId);

    /**
     * List all organizations.
     *
     * @return all organizations, never {@code null}
     */
    List<OrganizationInfo> list();

    /**
     * Resolve the organization id that a department belongs to.
     *
     * @param deptId department id
     * @return owning organization id, or {@code null} when not found
     */
    Long queryCompanyIdByDeptId(Long deptId);

    /**
     * Lifecycle decision for an organization: disabled/expired deny reason and
     * seat-quota verdict, resolved with the host's cached judgement.
     *
     * @param companyId organization id
     * @return lifecycle status, never {@code null}; {@code denyReason} and
     *         {@code quotaDenyReason} are {@code null} when allowed
     */
    OrganizationLifecycleStatus lifecycleStatus(Long companyId);

    /**
     * Whether an organization currently allows entry (not disabled, not
     * expired).
     *
     * @param companyId organization id
     * @return {@code true} when allowed; {@code true} also when the id is
     *         {@code null} or unknown, matching host gate semantics
     */
    default boolean isAllowed(Long companyId) {
        OrganizationLifecycleStatus status = lifecycleStatus(companyId);
        return status == null || status.getDenyReason() == null;
    }
}
