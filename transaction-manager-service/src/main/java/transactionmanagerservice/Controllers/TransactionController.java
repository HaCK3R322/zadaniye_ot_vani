package transactionmanagerservice.Controllers;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import transactionmanagerservice.Entities.Transaction;
import transactionmanagerservice.Services.TransactionService;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/transactions")
@AllArgsConstructor
public class TransactionController {
    private final TransactionService transactionService;

    @GetMapping
    public List<Transaction> getAllTransactions(){return transactionService.getAllTransactions();}

    @GetMapping("/{id}")
    public Transaction getTransaction(@PathVariable("id") int id){return transactionService.getTransaction(id);}

    @PostMapping
    public String createTransaction(@RequestParam int fromId, @RequestParam int toId, @RequestParam BigDecimal amount){
        transactionService.makeTransaction(fromId, toId, amount);
        return "Transaction created";
    }
}