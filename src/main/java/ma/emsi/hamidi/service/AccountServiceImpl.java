package ma.emsi.hamidi.service;

import ma.emsi.hamidi.dto.BankAccountRequestDTO;
import ma.emsi.hamidi.dto.BankAccountResponseDTO;
import ma.emsi.hamidi.entities.BankAccount;
import ma.emsi.hamidi.mappers.AccountMappers;
import ma.emsi.hamidi.repositories.BankAccountRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.UUID;

@Service
@Transactional
public class AccountServiceImpl implements AccountService{
    @Autowired
    private BankAccountRepository bankAccountRepository;

    @Autowired
    private AccountMappers accountMappers;

    @Override

    public BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountDTO) {
        BankAccount bankAccount = BankAccount.builder()
                .id(UUID.randomUUID().toString())
                .createdAt(new Date())
                .balance(bankAccountDTO.getBalance())
                .currency(bankAccountDTO.getCurrency())
                .type(bankAccountDTO.getType())
                .build();
        BankAccount saveBankAccount = bankAccountRepository.save(bankAccount);
        BankAccountResponseDTO bankAccountResponseDTO = accountMappers.fromBankAccount(saveBankAccount);
        return bankAccountResponseDTO;
    }
}
