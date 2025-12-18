package cab.project.transaction.service;
import cab.project.transaction.dto.PageMerchant;
import cab.project.transaction.dto.TransactionMerchantDTO;
import cab.project.transaction.model.BkgTransactionPhase;
import cab.project.transaction.repository.BkgTransactionPhaseRepository;
import cab.project.transaction.repository.MerchantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

@Service
public class MerchantService  implements  IMerchantService {

    private  final MerchantRepository merchantRepository;

    LocalDateTime startDateTime;
    LocalDateTime endDateTime;

    public MerchantService(MerchantRepository merchantRepository) {
        this.merchantRepository = merchantRepository;

    }

    @Override
    public PageMerchant getTransactionsWithMerchants(LocalDate startDate, LocalDate endDate, Pageable pageable) {
        verifyDate(startDate,endDate);
        Page<TransactionMerchantDTO> transactions = merchantRepository.findTransactionsWithMatchingMerchant(startDateTime, endDateTime, pageable);
        return new PageMerchant(transactions.getContent(), transactions.getTotalElements(), transactions.getTotalPages());
    }

    @Override
    public void  verifyDate(LocalDate startDate, LocalDate endDate){

        if(startDate==null || endDate==null || String.valueOf(startDate).isBlank() || String.valueOf(endDate).isBlank()){
            LocalDate today=LocalDate.now();
            startDateTime=today.atStartOfDay();
            endDateTime=today.atTime(LocalTime.MAX);

        }else {
            startDateTime=startDate.atStartOfDay();
            endDateTime=endDate.atTime(LocalTime.MAX);
        }

    }




}
