package cab.project.transaction.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "KHQR_MERCHANT")

public class  KhqrMerchant{
    @Id
    @Column(name = "ID")
    private Integer id;

    @Column(name = "MERCHANT_ID")
    private  String  merchantId;

    @Column(name = "MERCHANT_NAME")
    private  String merchantName;

    @Column(name = "MERCHANT_BRANCH")
    private  String merchantBranch;

    @Column(name = "CCY")
    private  String ccy;

    @Column(name = "ACCOUNT")
    private String account;


}
