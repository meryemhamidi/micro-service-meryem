package ma.emsi.hamidi.web;

import ma.emsi.hamidi.dto.BankAccountRequestDTO;
import ma.emsi.hamidi.dto.BankAccountResponseDTO;
import ma.emsi.hamidi.entities.BankAccount;
import ma.emsi.hamidi.repositories.BankAccountRepository;
import ma.emsi.hamidi.service.AccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;

@RestController
@RequestMapping("/api")
public class AccountRestController {
    @Autowired
    private BankAccountRepository bankAccountRepository;
    @Autowired
    private AccountService accountService;
    @GetMapping("/bankAccounts")
    public List<BankAccount> bankAccounts() {
        return bankAccountRepository.findAll();
    }
    @GetMapping("/bankAccounts/{id}")
    public BankAccount bankAccounts(@PathVariable String id) {
        return bankAccountRepository.findById(id)
                .orElseThrow(()-> new RuntimeException(String.format("account has not been found!")));
    }
    @PostMapping("/bankAccounts")
    public BankAccountResponseDTO save(@RequestBody BankAccountRequestDTO requestDTO){
        return accountService.addAccount(requestDTO);

    }
    @PutMapping("/bankAccounts/{id}")
    public BankAccount update(@PathVariable String id, @RequestBody BankAccount bankAccount){
        BankAccount account = bankAccountRepository.findById(id).orElseThrow();
        if (bankAccount.getBalance() != null ) account.setBalance(bankAccount.getBalance());
        if (bankAccount.getType() != null ) account.setType(bankAccount.getType());
        if (bankAccount.getCurrency() != null ) account.setCurrency(bankAccount.getCurrency());
        if (bankAccount.getCreatedAt() != null ) account.setCreatedAt(new Date());
        account.setId(id);
        return bankAccountRepository.save(account);

    }

    @DeleteMapping("/bankAccounts/{id}")
    public void deleteAccount(@PathVariable String id) {
        bankAccountRepository.deleteById(id);
    }


}
