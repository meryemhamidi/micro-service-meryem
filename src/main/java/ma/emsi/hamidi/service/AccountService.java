package ma.emsi.hamidi.service;

import ma.emsi.hamidi.dto.BankAccountRequestDTO;
import ma.emsi.hamidi.dto.BankAccountResponseDTO;

public interface AccountService {
    public BankAccountResponseDTO addAccount(BankAccountRequestDTO bankAccountDTO);
}
