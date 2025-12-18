package cab.project.transaction.controller;
import cab.project.transaction.dto.PageTransactionResponseDTO;
import cab.project.transaction.dto.TransactionCountStatusDTO;
import cab.project.transaction.model.BkgTransactionPhase;
import cab.project.transaction.service.BkgTransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@Lazy
@RestController
@RequestMapping("/api/v1/transactions")
public class BkgTransactionController {
    private final BkgTransactionService transactionService;
    @Autowired
    public BkgTransactionController(BkgTransactionService transactionService){
        this.transactionService=transactionService;
    }

    @GetMapping("/getAllTransactions")
    public PageTransactionResponseDTO getTransactions(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) String searchType
            )
    {
        Pageable pageable = PageRequest.of(0, 4, Sort.by("id").descending());
        return transactionService.findTransactions(query,searchType, pageable);
    }

    @GetMapping("/countStatus")
    public TransactionCountStatusDTO getTransactionErrandSuc(
           @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
           @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate)
    {
    return transactionService.getBakongTransactionERRandSUS(startDate,endDate);
    }

    @GetMapping("/{txnId}")
    public List<BkgTransactionPhase> getTransactionPhases(@PathVariable("txnId") Integer txnId)
    {
        return transactionService.getTransactionPhases(txnId);
    }

    @GetMapping("/tableTransactionSuc")
    public PageTransactionResponseDTO getTransactionSuc(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ){
        Pageable pageable = PageRequest.of(0, 4, Sort.by("id").descending());
        return transactionService.getTransactionSuc(startDate,endDate, pageable);
    }

    @GetMapping("/tableTransactionErr")
    public PageTransactionResponseDTO getTransactionErr(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
    ){
        Pageable pageable = PageRequest.of(0, 4, Sort.by("id").descending());

        return transactionService.getTableTransactionErr(startDate,endDate, pageable);

    }

}