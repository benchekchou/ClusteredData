package hamza.patient.net.clustereddata.requetResponse;

import hamza.patient.net.clustereddata.dtos.TransactionDTO;

public record ResponseTransaction(
    TransactionDTO transaction,
    boolean valid,
    String reason
) {}
