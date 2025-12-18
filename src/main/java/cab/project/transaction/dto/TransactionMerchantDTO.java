package cab.project.transaction.dto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class TransactionMerchantDTO {
    public TransactionMerchantDTO(Integer id, String xref,
                                  String fccRef, String txnHash,
                                  String transactionAmount,String txnType,
                                  String status,LocalDateTime createdAt,
                                  String transferType,String srcBankCode,
                                  String srcAccNo,String srcAccCcy,
                                  String srcAccName,String destBankCode,
                                  String destAccNo,String destAccCcy,String destAccName
                                  ) {
        this.id = id;
        this.xref = xref;
        this.fccRef = fccRef;
        this.txnHash = txnHash;
        this.transactionAmount=transactionAmount;
        this.txnType=txnType;
        this.status=status;
        this.createdAt=createdAt;
        this.transferType=transferType;

        this.srcBankCode=srcBankCode;
        this.srcAccNo=srcAccNo;
        this.srcAccCcy=srcAccCcy;
        this.srcAccName=srcAccName;

        this.destBankCode=destBankCode;
        this.destAccNo=destAccNo;
        this.destAccCcy=destAccCcy;
        this.destAccName=destAccName;
    }

    private  Integer id;
    private  String xref;
    private  String fccRef;
    private  String txnHash;
    private  String instructionRef;
    private String paymentRef;
    private  String transactionAmount;
    private  String txnType;
    private  String status;
    private LocalDateTime createdAt;
    private  String transferType;

    //Source account
    private  String srcBankCode;
    private  String srcAccNo;
    private  String srcAccCcy;
    private  String srcAccName;

    //Destination account
    private  String destBankCode;
    private  String destAccNo;
    private  String destAccCcy;
    private  String destAccName;


}