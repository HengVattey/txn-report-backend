package cab.project.transaction.repository;
import cab.project.transaction.dto.TransactionMerchantDTO;
import cab.project.transaction.model.KhqrMerchant;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.time.LocalDateTime;


public interface MerchantRepository extends JpaRepository<KhqrMerchant, Integer> {

    @Query( "SELECT new cab.project.transaction.dto.TransactionMerchantDTO(b.id,b.xref,b.fccRef,b.txnHash,b." +
            "transactionAmount,b.txnType, b.status,b.createdAt," +
            "b.transferType,b.srcBankCode,b.srcAccNo,b.srcAccCcy," +
            "b.srcAccName,b.destBankCode,b.destAccNo,b.destAccCcy," +
            "b.destAccName) " +
            "FROM BkgTransaction b JOIN KhqrMerchant k ON b.destAccName = k.merchantBranch " +
            "WHERE b.createdAt BETWEEN :startDate AND :endDate"
    )
    Page<TransactionMerchantDTO> findTransactionsWithMatchingMerchant(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate,
            Pageable pageable);


}



