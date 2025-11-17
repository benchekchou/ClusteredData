package hamza.patient.net.clustereddata.controller;

import hamza.patient.net.clustereddata.dtos.TransactionDTO;
import hamza.patient.net.clustereddata.response.ResponseTransaction;
import hamza.patient.net.clustereddata.services.TransactionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@RestController
@RequestMapping("/api/transaction")
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @PostMapping
    public ResponseEntity<?> createTransaction(
            @Valid @RequestBody List<TransactionDTO> transactions) {
        List<ResponseTransaction> responseTransactions = transactionService.saveTransactions(transactions);
        return ResponseEntity.ok(responseTransactions);
    }
}
