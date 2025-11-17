package hamza.patient.net.clustereddata.validation;

import hamza.patient.net.clustereddata.dtos.TransactionDTO;
import hamza.patient.net.clustereddata.repo.TransactionRepository;
import hamza.patient.net.clustereddata.services.CodeIsoService;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class TransactionValidator {

    private final CodeIsoService codeIsoService;
    private final TransactionRepository transactionRepository;

    public TransactionValidator(CodeIsoService codeIsoService, TransactionRepository transactionRepository) {
        this.codeIsoService = codeIsoService;
        this.transactionRepository = transactionRepository;
    }

    /**
     * Validates a transaction DTO
     * @param dto the transaction to validate
     * @param processedIds IDs already processed in current batch
     * @return list of validation errors (empty if valid)
     */
    public List<String> validate(TransactionDTO dto, java.util.Set<String> processedIds) {
        List<String> errors = new ArrayList<>();

        // Check for duplicate in database
        if (transactionRepository.existsById(dto.getIdTransaction())) {
            errors.add("Transaction with id " + dto.getIdTransaction() + " already exists in database");
            return errors;
        }

        // Check for duplicate in current batch
        if (processedIds.contains(dto.getIdTransaction())) {
            errors.add("Transaction with id " + dto.getIdTransaction() + " already processed in batch");
            return errors;
        }

        // Validate ISO source
        if (!codeIsoService.isExist(dto.getFromIsoCode())) {
            errors.add("Source ISO code not available");
        }

        // Validate ISO destination
        if (!codeIsoService.isExist(dto.getToIsoCode())) {
            errors.add("Destination ISO code not available");
        }

        // ISO codes must be different
        if (dto.getFromIsoCode().equals(dto.getToIsoCode())) {
            errors.add("Source and destination ISO codes must be different");
        }

        return errors;
    }
}
