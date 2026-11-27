package cn.net.rjnetwork.qixiaozhu.spi.audit;

import cn.net.rjnetwork.qixiaozhu.audit.DataChangeLogEntry;

import java.util.List;

/**
 * Public data-change audit query contract.
 *
 * <p>The host records who changed which field from what to what in an
 * append-only log ({@code qixiaozhu_data_change_log}); sensitive values are
 * masked at write time. Plugins that need to show "recent changes on my
 * business tables" or audit plugin-side displays read through this contract
 * instead of depending on the host mapper.</p>
 */
public interface AuditProvider {

    /**
     * Paged audit entries, newest first.
     *
     * @param tableName optional table-name filter
     * @param bizId     optional business-id filter
     * @param operation optional operation filter
     *                  ({@code insert}/{@code update}/{@code delete}/{@code view})
     * @param page      1-based page
     * @param pageSize  page size
     * @return map with {@code list}/{@code total}/{@code page}/{@code pageSize},
     *         never {@code null}
     */
    java.util.Map<String, Object> getLogs(String tableName, String bizId, String operation,
                                          Integer page, Integer pageSize);

    /**
     * Audit entries for one table, newest first, unpaged convenience wrapper.
     *
     * @param tableName table name
     * @param limit     maximum rows
     * @return entries, never {@code null}
     */
    default List<DataChangeLogEntry> listByTable(String tableName, int limit) {
        Object list = getLogs(tableName, null, null, 1, limit).get("list");
        return list instanceof List<?> rows ? rows.stream()
                .filter(DataChangeLogEntry.class::isInstance)
                .map(DataChangeLogEntry.class::cast)
                .toList() : List.of();
    }
}
