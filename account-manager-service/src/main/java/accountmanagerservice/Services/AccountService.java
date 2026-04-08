package accountmanagerservice.Services;

import accountmanagerservice.Entities.Account;
import accountmanagerservice.Repositories.AccountRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class AccountService {
    private final AccountRepository accountRepository;

    public Account getAccount(int id){return  accountRepository.findById(id);}

    public List<Account> getAllAccounts(){return accountRepository.findAll();}
}