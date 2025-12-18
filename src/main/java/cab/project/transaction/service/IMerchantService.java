package cab.project.transaction.service;
import cab.project.transaction.dto.PageMerchant;
import cab.project.transaction.model.BkgTransactionPhase;
import org.springframework.data.domain.Pageable;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDate;
import java.util.List;

public interface IMerchantService {

    @Transactional(readOnly = true)
    PageMerchant getTransactionsWithMerchants(LocalDate startDate, LocalDate endDate, Pageable pageable);
    void verifyDate(LocalDate startDate, LocalDate endDate);
    ;
}
