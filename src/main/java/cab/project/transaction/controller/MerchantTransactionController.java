package cab.project.transaction.controller;
import cab.project.transaction.dto.PageMerchant;
import cab.project.transaction.service.MerchantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequestMapping("/api/v1/transactions")
public class MerchantTransactionController {

    @Autowired
    private  MerchantService merchantService;
    public  MerchantTransactionController(MerchantService merchantService){
        this.merchantService=merchantService;
    }

    @GetMapping("/merchant")
    public PageMerchant getMerchantTransaction(
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate){
        Pageable pageable = PageRequest.of(0, 4, Sort.by("id").descending());
        return merchantService.getTransactionsWithMerchants(startDate,endDate, pageable);
    }






}
