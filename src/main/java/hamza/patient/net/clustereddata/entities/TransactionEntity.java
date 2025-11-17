package hamza.patient.net.clustereddata.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.*;

import java.sql.Timestamp;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionEntity {

    @Id
    @NotBlank(message = "Transaction ID cannot be blank")
    private String idTransaction;
    
    @NotBlank(message = "Source ISO code cannot be blank")
    private String fromIsoCode;
    
    @NotBlank(message = "Destination ISO code cannot be blank")
    private String toIsoCode;
    
    @NotNull(message = "Timestamp cannot be null")
    private Timestamp timestamp;
    
    @Positive(message = "Amount must be positive")
    private double amount;
}

