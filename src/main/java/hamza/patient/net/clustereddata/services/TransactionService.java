package hamza.patient.net.clustereddata.services;

import hamza.patient.net.clustereddata.dtos.TransactionDTO;
import hamza.patient.net.clustereddata.mappers.TransactionMapper;
import hamza.patient.net.clustereddata.repo.TransactionRepository;
import hamza.patient.net.clustereddata.requetResponse.ResponseTransaction;
import hamza.patient.net.clustereddata.validation.TransactionValidator;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class TransactionService {

    private final TransactionRepository transactionRepository;
    private final TransactionMapper transactionMapper;
    private final TransactionValidator transactionValidator;

    public TransactionService(TransactionRepository transactionRepository,
                            TransactionMapper transactionMapper,
                            TransactionValidator transactionValidator) {
        this.transactionRepository = transactionRepository;
        this.transactionMapper = transactionMapper;
        this.transactionValidator = transactionValidator;
    }

    public List<TransactionDTO> getTransactions() {
        return transactionRepository.findAll()
                .stream()
                .map(transactionMapper::toDTO)
                .toList();
    }

    @Transactional
    public List<ResponseTransaction> saveTransactions(List<TransactionDTO> transactionDTOs) {
        List<ResponseTransaction> responses = new ArrayList<>();
        Set<String> processedIds = new HashSet<>();

        for (TransactionDTO dto : transactionDTOs) {
            List<String> errors = transactionValidator.validate(dto, processedIds);

            boolean valid = errors.isEmpty();
            String message = valid ? "Transaction valid" : String.join(" | ", errors);

            responses.add(new ResponseTransaction(dto, valid, message));

            if (valid) {
                transactionRepository.save(transactionMapper.toEntity(dto));
                processedIds.add(dto.getIdTransaction());
            }
        }

        return responses;
    }
}
