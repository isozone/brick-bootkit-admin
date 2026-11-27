package cn.net.rjnetwork.qixiaozhu.spi.permission;

/**
 * Public permission judgement contract.
 *
 * <p>Exposes the host super-admin determination so plugins can gate
 * privileged operations without depending on host service beans or internal
 * account entities.</p>
 */
public interface PermissionProvider {

    /**
     * Whether the given user is a super admin.
     *
     * @param userId account id
     * @return {@code true} when the user holds the super-admin privilege
     */
    boolean isSuperAccount(Long userId);

    /**
     * Whether the current request's user is a super admin.
     *
     * @return {@code true} when the current user holds the super-admin
     *         privilege; {@code false} when no user context is present
     */
    boolean isCurrentUserSuper();

    /**
     * Permission codes granted to a user, aggregated across the user's roles.
     *
     * <p>Default returns an empty set: hosts that do not expose permission
     * codes keep the previous two-method contract working unchanged.</p>
     *
     * @param userId account id
     * @return permission codes, never {@code null}
     */
    default java.util.Set<String> getPermCodes(Long userId) {
        return java.util.Set.of();
    }

    /**
     * Whether a user holds a specific permission code.
     *
     * <p>Super accounts are treated as holding every permission.</p>
     *
     * @param userId    account id
     * @param permCode  permission code to check
     * @return {@code true} when granted
     */
    default boolean hasPermission(Long userId, String permCode) {
        if (permCode == null || permCode.isBlank()) {
            return false;
        }
        if (isSuperAccount(userId)) {
            return true;
        }
        return getPermCodes(userId).contains(permCode);
    }
}
