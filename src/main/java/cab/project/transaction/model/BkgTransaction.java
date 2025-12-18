package cab.project.transaction.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;

@Getter
@Entity
@Table(name = "BKG_TRANSACTION")
public class BkgTransaction {

    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "XREF")
    private String xref;

    @Column(name = "FCCREF")
    private String fccRef;

    @Column(name = "TXN_HASH")
    private String txnHash;

    @Column(name = "INSTRUCTION_REF")
    private String instructionRef;

    @Column(name = "PAYMENT_REF")
    private String paymentRef;

    @Column(name = "TRANSFER_AMOUNT")
    private String transactionAmount;

    @Column(name = "TXN_TYPE")
    private String txnType;

    @Column(name = "STATUS")
    private String status;

    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;

    @Column(name = "TRANSFER_TYPE")
    private String transferType;

    @Column(name = "SRC_BANK_CODE")
    private String srcBankCode;

    @Column(name = "SRC_ACC_NO")
    private String srcAccNo;

    @Column(name = "SRC_ACC_CCY")
    private String srcAccCcy;

    @Column(name = "SRC_ACC_NAME")
    private String srcAccName;

    @Column(name = "DEST_BANK_CODE")
    private String destBankCode;

    @Column(name = "DEST_ACC_NO")
    private String destAccNo;

    @Column(name = "DEST_ACC_CCY")
    private String destAccCcy;

    @Column(name = "DEST_ACC_NAME")
    private String destAccName;

    @Column(name = "CREATED_BY")
    private String createdBy;

    @Column(name = "UPDATED_AT")
    private LocalDateTime updatedAt;

    @Column(name = "UPDATED_BY")
    private String updatedBy;

    @Column(name = "QR")
    private String qr;

    @Column(name = "FEE_AMOUNT")
    private String feeAmount;

    @Column(name = "FEE_CCY")
    private String feeCcy;

    @Column(name = "KHQR_MERCHANT_STATUS")
    private String khqrMerchantStatus;

}