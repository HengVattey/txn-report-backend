package cab.project.transaction.service;
import cab.project.transaction.dto.PageTransactionResponseDTO;
import cab.project.transaction.dto.TransactionCountStatusDTO;
import cab.project.transaction.model.BkgTransactionPhase;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

public interface IBkgTransactionService {
    PageTransactionResponseDTO findTransactions(String query, String searchType, Pageable pageable);

    @Transactional(readOnly = true)
    List<BkgTransactionPhase> getTransactionPhases(Integer txnId);

    @Transactional(readOnly = true)
    TransactionCountStatusDTO getBakongTransactionERRandSUS(LocalDate startDate, LocalDate endDate);

    @Transactional(readOnly = true)
    PageTransactionResponseDTO getTransactionSuc(LocalDate startDate, LocalDate endDate, Pageable pageable);

    @Transactional(readOnly = true)
    PageTransactionResponseDTO getTableTransactionErr(LocalDate startDate, LocalDate endDate, Pageable pageable);
    void verifyDate(LocalDate startDate, LocalDate endDate);
}
