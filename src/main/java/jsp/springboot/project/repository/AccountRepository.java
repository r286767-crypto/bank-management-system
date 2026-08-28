package jsp.springboot.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.springboot.project.entity.Account;
import jsp.springboot.project.entity.Bank;
import jsp.springboot.project.enums.AccountType;

public interface AccountRepository  extends JpaRepository<Account,Integer>{
    
	List<Account> findByBank(Bank bank);

	List<Account> findByAccountType(AccountType accountType);

	
	@Query("select a from Account a where a.balance>?1")
	List<Account> getByBalance(Double balanceValue);

	Optional<Account> findByAccountNumber(Long accountNumber);

}
