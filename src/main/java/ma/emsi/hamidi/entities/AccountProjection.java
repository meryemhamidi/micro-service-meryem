package ma.emsi.hamidi.entities;

import ma.emsi.hamidi.enums.AccountType;
import org.springframework.data.rest.core.config.Projection;

@Projection(types = BankAccount.class, name = "p1")
public interface AccountProjection {
    String getId();
    String getBalance();
    AccountType getType();

}
