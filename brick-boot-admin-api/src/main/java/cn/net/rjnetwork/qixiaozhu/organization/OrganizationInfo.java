package cn.net.rjnetwork.qixiaozhu.organization;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * Public organization (company/department tree node) snapshot used by plugins.
 *
 * <p>Mirrors the host {@code qixiaozhu_company} lifecycle columns: {@code status}
 * uses {@code ok}/{@code lock}, and {@code expireTime}/{@code maxAccountCount}
 * are {@code null} when unlimited.</p>
 */
@Data
public class OrganizationInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    private Long id;
    private String company;
    private String companyCode;
    private String type;
    private Long parentId;
    private String status;
    private Date expireTime;
    private Integer maxAccountCount;
}
