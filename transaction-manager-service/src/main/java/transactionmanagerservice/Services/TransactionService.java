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

    public void makeTransaction(int fromAccountId, int toAccountId, BigDecimal amount){
        Transaction t = new Transaction();
        t.setFromAccountId(fromAccountId);
        t.setToAccountId(toAccountId);
        t.setAmount(amount);
        t.setStatus("PENDING");
        transactionRepository.save(t);
    }

    public Transaction getTransaction(int id){return transactionRepository.findById(id);}

    public List<Transaction> getAllTransactions(){return transactionRepository.findAll();}
}