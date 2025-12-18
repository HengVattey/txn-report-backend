package cab.project.transaction.dto;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor

public class TransactionCountStatusDTO {
  private   long successCount;
  private   long errorCount;
}