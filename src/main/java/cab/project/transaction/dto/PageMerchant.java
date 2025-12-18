package cab.project.transaction.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import java.util.List;

@Getter
@AllArgsConstructor
@NoArgsConstructor

public class PageMerchant {
    List<TransactionMerchantDTO> content;
  private  long totalElements;
  private   long totalPages;





}
