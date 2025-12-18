package cab.project.transaction.service;
import cab.project.transaction.constant.Constant;
import cab.project.transaction.dto.PageTransactionResponseDTO;
import cab.project.transaction.dto.StatusDTO;
import cab.project.transaction.dto.TransactionCountStatusDTO;
import cab.project.transaction.model.BkgTransactionPhase;
import cab.project.transaction.model.BkgTransaction;
import cab.project.transaction.repository.BkgTransactionPhaseRepository;
import cab.project.transaction.repository.BkgTransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Lazy
@Service
public  class BkgTransactionService implements  IBkgTransactionService {
    private final BkgTransactionRepository bkgTransactionRepository;
    private  final BkgTransactionPhaseRepository bkgTransactionPhaseRepository;

    LocalDateTime startDateTime;
    LocalDateTime endDateTime;

    @Autowired
    public BkgTransactionService(BkgTransactionRepository bkgTransactionRepository,
                                 BkgTransactionPhaseRepository bkgTransactionPhaseRepository)
    {
        this.bkgTransactionRepository = bkgTransactionRepository;
        this.bkgTransactionPhaseRepository = bkgTransactionPhaseRepository;
    }


    @Override
    public PageTransactionResponseDTO findTransactions(String query, String searchType, Pageable pageable)
    {


        Specification<BkgTransaction> spec = (root, criteriaQuery, criteriaBuilder) -> {
            if (query == null || query.isBlank() || searchType == null || searchType.isBlank()) {
                return null;
            }
            String searchTerm = "%" + query.toLowerCase() + "%";
            switch (searchType.toLowerCase()) {
                case "flexcube":
                    return criteriaBuilder.like(criteriaBuilder.lower(root.get(Constant.FCCREF)), searchTerm);
                case "xref":
                    return criteriaBuilder.like(criteriaBuilder.lower(root.get(Constant.XREF)), searchTerm);
                case "hash":
                    return criteriaBuilder.like(criteriaBuilder.lower(root.get(Constant.TXNHASH)), searchTerm);
                default:
                    return null;
            }
        };
        Page<BkgTransaction> transactions=bkgTransactionRepository.findAll(spec,pageable);


        return new PageTransactionResponseDTO(transactions);

    }

    @Transactional(readOnly = true)
    @Override
    public List<BkgTransactionPhase> getTransactionPhases(Integer txnId) {
        return this.bkgTransactionPhaseRepository.findByTxnId(txnId);
    }


    @Override
    public TransactionCountStatusDTO getBakongTransactionERRandSUS(LocalDate startDate, LocalDate endDate)
    {
    if(startDate==null || endDate==null || String.valueOf(startDate).isBlank() || String.valueOf(endDate).isBlank()){
    LocalDate today=LocalDate.now();
    startDateTime=today.atStartOfDay();
    endDateTime=today.atTime(LocalTime.MAX);
    }else{
    startDateTime=startDate.atStartOfDay();
    endDateTime=endDate.atTime(LocalTime.MAX);
    }
        List<StatusDTO> counts = bkgTransactionRepository.countSuccessAndErrorByDate(startDateTime, endDateTime);
        Map<String, Long> countMap = counts.stream().collect(Collectors.toMap(StatusDTO::getStatus, StatusDTO::getCount));
        long countSuc = countMap.getOrDefault(Constant.SUC, 0L);
        long countErr = countMap.getOrDefault(Constant.ERR, 0L);
    return  new TransactionCountStatusDTO(countSuc,countErr);
    }

    @Override
    public PageTransactionResponseDTO getTransactionSuc(LocalDate startDate, LocalDate endDate, Pageable pageable)
    {
        verifyDate(startDate, endDate);
        Page<BkgTransaction> transactionSuccess=bkgTransactionRepository.findByStatusAndCreatedAtBetween(Constant.SUC,startDateTime,endDateTime,pageable);
        return new PageTransactionResponseDTO(transactionSuccess);
    }


    @Override
    public PageTransactionResponseDTO getTableTransactionErr(LocalDate startDate, LocalDate endDate, Pageable pageable)
    {
        verifyDate(startDate, endDate);
        Page<BkgTransaction> transactionError=bkgTransactionRepository.findByStatusAndCreatedAtBetween(Constant.ERR,startDateTime,endDateTime,pageable);
        return new PageTransactionResponseDTO(transactionError);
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



