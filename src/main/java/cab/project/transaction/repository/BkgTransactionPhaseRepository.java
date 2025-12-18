package cab.project.transaction.repository;
import cab.project.transaction.model.BkgTransactionPhase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BkgTransactionPhaseRepository extends JpaRepository<BkgTransactionPhase,Integer> {
  List<BkgTransactionPhase> findByTxnId(Integer txnId);
}
