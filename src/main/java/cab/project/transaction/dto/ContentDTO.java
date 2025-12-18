package cab.project.transaction.dto;

import cab.project.transaction.model.BkgTransaction; // Make sure this import is correct
import lombok.Getter;

import java.math.BigDecimal;
import java.time.LocalDateTime;


@Getter
public class ContentDTO {

    private final Integer id;
    private final String xref;
    private final String fccRef;
    private final String txnHash;
    private final  String txnType;
    private  final String transferType;
    private final BigDecimal transactionAmount;
    private final String status;
    private final LocalDateTime createdAt;
//    =====Source
    private  final  String srcBankCode;
    private  final  String srcAccNo;
    private  final  String srcAccCcy;
    private final String srcAccName;

//    =====Destination
    private final String destBankCode;
    private final String destAccNo;
    private final String destAccCcy;
    private final String destAccName;


    public ContentDTO(BkgTransaction entity) {
        this.id = entity.getId();
        this.xref = entity.getXref();
        this.fccRef = entity.getFccRef();
        this.txnHash = entity.getTxnHash();
        this.transactionAmount = BigDecimal.valueOf(Double.parseDouble(entity.getTransactionAmount()));
        this.status = entity.getStatus();
        this.createdAt = entity.getCreatedAt();
        this.srcAccName = entity.getSrcAccName();
        this.destAccName = entity.getDestAccName();
        this.txnType=entity.getTxnType();
        this.transferType= entity.getTransferType();
        this.srcBankCode= entity.getSrcBankCode();
        this.srcAccNo=entity.getSrcAccNo();
        this.srcAccCcy=entity.getSrcAccCcy();
        this.destBankCode=entity.getDestBankCode();
        this.destAccNo=entity.getDestAccNo();
        this.destAccCcy=entity.getDestAccCcy();
    }
}