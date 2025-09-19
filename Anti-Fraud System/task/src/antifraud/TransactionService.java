package antifraud;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class TransactionService {

    public ResponseEntity<TransactionResponse> validateTransaction(TransactionRequest transactionRequest) {
        if (transactionRequest.getAmount() <= 200) {
            return ResponseEntity.ok(new TransactionResponse("ALLOWED"));
        } else if (transactionRequest.getAmount() <= 1500) {
            return ResponseEntity.ok(new TransactionResponse("MANUAL_PROCESSING"));
        } else {
            return ResponseEntity.ok(new TransactionResponse("PROHIBITED"));
        }
    }
}
