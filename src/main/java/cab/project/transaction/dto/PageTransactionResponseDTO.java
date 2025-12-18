package cab.project.transaction.dto;
import cab.project.transaction.model.BkgTransaction; // Make sure this import is correct
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.domain.Page;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@NoArgsConstructor(force = true)
public class PageTransactionResponseDTO {

    private final List<ContentDTO> content;
    private final long totalElements;
    private final long totalPages;

    public PageTransactionResponseDTO(Page<BkgTransaction> transactionPage) {
        this.content = transactionPage.getContent().stream()
                .map(ContentDTO::new)
                .collect(Collectors.toList());
        this.totalElements = transactionPage.getTotalElements();
        this.totalPages=transactionPage.getTotalPages();
    }
}