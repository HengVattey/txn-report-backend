package cab.project.transaction.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "BKG_TRANSACTION_PHASE")

public class BkgTransactionPhase {
    @Id
    @Column(name = "ID")
    private Integer id;
    @Column(name = "TXN_ID")
    private Integer txnId;
    @Column(name = "PHASE_STEP")
    private String phaseStep;
    @Column(name = "RES_CODE")
    private String resCode;
    @Column(name = "RES_MARK")
    private String resMark;
    @Column(name = "EXCEPTION")
    private String exception;
    @Column(name = "CREATED_AT")
    private LocalDateTime createdAt;
    @Column(name = "PHASE_REMARK")
    private String phaseRemark;


}
