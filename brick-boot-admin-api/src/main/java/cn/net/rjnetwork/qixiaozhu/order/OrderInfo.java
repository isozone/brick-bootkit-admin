package cn.net.rjnetwork.qixiaozhu.order;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

/**
 * Public order ledger snapshot used by plugins.
 *
 * <p>Read-only projection of the host {@code qixiaozhu_order_info} table.
 * Amounts are in fen ({@code amountFen}); {@code payStatus} follows the host
 * ledger convention ({@code 0} pending, {@code 1} paid). Secret-bearing
 * extension payloads are never exposed through this contract.</p>
 */
@Data
public class OrderInfo implements Serializable {

    private static final long serialVersionUID = 1L;

    private String uuid;
    private String orderNs;
    private String sourceCode;
    private String title;
    private Integer price;
    private Integer amountFen;
    private Long configId;
    private String concatGoodTable;
    private String concatGoodId;
    private String concatUserTable;
    private String concatUserUuid;
    private Integer payStatus;
    private Date createTime;
    private Date paidTime;
    private Date deliverRequestTime;
    private Date deliverAckTime;
    private Long companyId;
    private Long deptId;
    private String note;
    private String payWay;
    private String payChannel;
    private String payOrderNs;
    private String tradeState;
    private Integer orderState;
    private String phone;
    private String email;
}
