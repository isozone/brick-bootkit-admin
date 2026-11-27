package cn.net.rjnetwork.qixiaozhu.audit;

import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

/**
 * Public data-change audit entry used by plugins.
 *
 * <p>Projection of the host {@code qixiaozhu_data_change_log} table. The log
 * is append-only; sensitive values arrive already masked ({@code ***}) by the
 * host writer, so plugins can render them as-is.</p>
 */
@Data
public class DataChangeLogEntry implements Serializable {

    private static final long serialVersionUID = 1L;

    /** Host operation constants mirrored for convenience. */
    public static final String OPERATION_INSERT = "insert";
    public static final String OPERATION_UPDATE = "update";
    public static final String OPERATION_DELETE = "delete";
    public static final String OPERATION_VIEW = "view";

    private Long id;
    private String tableName;
    private String bizId;
    private String operation;
    private String changedFields;
    private String beforeValue;
    private String afterValue;
    private Long operatorId;
    private String operatorName;
    private String api;
    private String clientIp;
    private LocalDateTime createTime;
    private Long companyId;
    private Long deptId;
}
