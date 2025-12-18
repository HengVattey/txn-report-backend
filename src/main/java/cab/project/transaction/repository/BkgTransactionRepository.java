package cab.project.transaction.repository;
import cab.project.transaction.dto.StatusDTO;
import cab.project.transaction.model.BkgTransaction;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface BkgTransactionRepository extends JpaRepository<BkgTransaction, Integer>, JpaSpecificationExecutor<BkgTransaction> {
    @Query("SELECT new cab.project.transaction.dto.StatusDTO(b.status, COUNT(b)) " +
            "FROM BkgTransaction b " +
            "WHERE b.createdAt BETWEEN :startDate AND :endDate AND b.status IN ('SUC', 'ERR') " +
            "GROUP BY b.status")
    List<StatusDTO> countSuccessAndErrorByDate(
            @Param("startDate") LocalDateTime startDate,
            @Param("endDate") LocalDateTime endDate
    );

    Page<BkgTransaction> findByStatusAndCreatedAtBetween(String status, LocalDateTime startDate, LocalDateTime endDate, Pageable pageable);
}