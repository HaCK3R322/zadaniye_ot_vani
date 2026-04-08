package transactionmanagerservice.Services;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import transactionmanagerservice.Entities.Transaction;
import transactionmanagerservice.Repositories.TransactionRepository;

import java.math.BigDecimal;
import java.util.List;

@Service
@AllArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;

    public void makeTransaction(int id, int fromAccountId, int toAccountId, BigDecimal amount){
        Transaction t = new Transaction(id, fromAccountId, toAccountId, amount, "PENDING");
        transactionRepository.save(t);
    }

    public Transaction getTransaction(int id){return transactionRepository.findById(id);}

    public List<Transaction> getAllTransactions(int id){return transactionRepository.findAll();}
}