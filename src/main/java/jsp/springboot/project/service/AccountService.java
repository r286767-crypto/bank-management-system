package jsp.springboot.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import jsp.springboot.project.dto.ResponseStructure;
import jsp.springboot.project.entity.Account;
import jsp.springboot.project.entity.Bank;
import jsp.springboot.project.enums.AccountType;
import jsp.springboot.project.exception.IdNotFoundException;
import jsp.springboot.project.exception.InvalidDataException;
import jsp.springboot.project.exception.NoRecordAvailableException;
import jsp.springboot.project.repository.AccountRepository;
import jsp.springboot.project.repository.BankRepository;

@Service
public class AccountService {
	
	@Autowired
private AccountRepository accountRepository;
	
	@Autowired
	private BankRepository bankRepository;
	
	 //save account
	public ResponseStructure<Account> saveAccount(Account account) {

		if(account.getAccountType()==AccountType.SAVINGS || account.getAccountType()==AccountType.CURRENT ) {
			if(account.getBalance()<5000)
				 throw new InvalidDataException("Minimum balance for Savings and Current account is 5000");
		}
	    Bank bank = bankRepository.findById(account.getBank().getBankId()).orElseThrow(() -> new IdNotFoundException("Bank not found"));

	    account.setBank(bank);

	    Account a = accountRepository.save(account);

	    ResponseStructure<Account> res = new ResponseStructure<>();

	    res.setStatusCode(201);
	    res.setMessage("account record saved successfully");
	    res.setData(a);

	    return res;
	}
	//get all account
	public ResponseStructure<List<Account>> getAllAccount() throws NoRecordAvailableException {
		List<Account> a=accountRepository.findAll();
		ResponseStructure<List<Account>> res=new ResponseStructure<List<Account>>();
		if(a.isEmpty()) throw new NoRecordAvailableException("account is not present");
		else{
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("accounts fetched");
			res.setData(a);
			return res;
		}
	}
	
	//get acc by id
	public ResponseStructure<Account> getAccountById(@PathVariable Integer id) throws NoRecordAvailableException {
		Account a=accountRepository.findById(id).orElseThrow(()-> new NoRecordAvailableException("NO account available"));
		ResponseStructure<Account> res=new ResponseStructure<>();
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("account fetched");
			res.setData(a);
			return res;
		}
	
	
	//delete
	public ResponseStructure<String> DeleteAccount(Integer id) throws NoRecordAvailableException {
		Account a=accountRepository.findById(id).orElseThrow(()-> new NoRecordAvailableException("NO account available"));
		accountRepository.delete(a);
		
		 ResponseStructure<String> res = new ResponseStructure<>();
		    res.setStatusCode(HttpStatus.OK.value());
		    res.setMessage("Account deleted successfully");
		    res.setData("Success");
		    return res;
	}
	
	//get acc by bank
	public ResponseStructure<List<Account>> getAccountByBank(@PathVariable Integer  bankid) throws NoRecordAvailableException {
		 Bank bank = bankRepository.findById(bankid).orElseThrow(() ->new NoRecordAvailableException("Bank with id " + bankid + " not found"));
		 
		List<Account> accounts=accountRepository.findByBank(bank);
		if (accounts.isEmpty()) {
			throw new NoRecordAvailableException( "No accounts found for bank id " + bankid);
	    }

	    ResponseStructure<List<Account>> res = new ResponseStructure<>();

	    res.setStatusCode(HttpStatus.OK.value());
	    res.setMessage("accounts fetched");
	    res.setData(accounts);

	    return res;
	}
	
	
	
	//get acc by acctype
	public ResponseStructure<List<Account>> getAccountByType(@PathVariable AccountType accountType) throws NoRecordAvailableException {
		List<Account> accounts=accountRepository.findByAccountType(accountType);
		if(accounts.isEmpty())
			throw new NoRecordAvailableException("NO ACCOUNTS FOUND");
		else {
		ResponseStructure<List<Account>> res=new ResponseStructure<>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("account fetched");
		res.setData(accounts);
		return res;
		}
	}
	
	
	
	//get acc by balance range
	public ResponseStructure<List<Account>> getAccountByBalance(Double balanceValue) throws NoRecordAvailableException {
		List<Account> accounts=accountRepository.getByBalance(balanceValue);
		if(accounts.isEmpty())
			throw new NoRecordAvailableException("NO ACCOUNTS FOUND");
		else {
		ResponseStructure<List<Account>> res=new ResponseStructure<>();
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("account fetched");
		res.setData(accounts);
		return res;	}
	}
	
	
	//get acc by acc num
	public ResponseStructure<Account>  getAccountByAccountNumber(Long accountNumber) throws NoRecordAvailableException {
		Account account= accountRepository.findByAccountNumber(accountNumber).orElseThrow(()-> new NoRecordAvailableException("NO account available"));

	ResponseStructure<Account> res=new ResponseStructure<>();
	res.setStatusCode(HttpStatus.OK.value());
	res.setMessage("account fetched");
	res.setData(account);
	return res;	
	}
	
	
	
	
	//get by sorting
		public ResponseStructure<List<Account>> getBySorting(String fieldName) throws NoRecordAvailableException {
			{
				List<Account> accounts = accountRepository.findAll(Sort.by(fieldName).ascending());
				ResponseStructure<List<Account>> res = new ResponseStructure<>();
				if (accounts.isEmpty()) {
					throw new NoRecordAvailableException("no record to display ");
				} else {
					res.setStatusCode(HttpStatus.OK.value());
					res.setMessage(" list of accounts found");
					res.setData(accounts);
					return res;
				}
			}
		}
			
			
		//deposit amount
		public ResponseStructure<Account> deposit(Long accountNumber, Double amount) throws NoRecordAvailableException {
			Account account=accountRepository.findByAccountNumber(accountNumber).orElseThrow(()->
			new NoRecordAvailableException("No account present to deposit the amount"));
			
			if(amount<=0) {
				throw new InvalidDataException("AMOUNT must be greater then 0");
			}
			
			account.setBalance(account.getBalance()+amount);
			accountRepository.save(account);
			
			ResponseStructure<Account> res=new ResponseStructure<>();
			 res.setStatusCode(HttpStatus.OK.value());
			 res.setMessage("Amount deposited successfully");
		   res.setData(account);
			
			return res;
		}
		
		
		
		//withdraw amount
		public ResponseStructure<Account> withdraw(Long accountNumber, Double amount) throws NoRecordAvailableException {
			Account account=accountRepository.findByAccountNumber(accountNumber).orElseThrow(()->
			new NoRecordAvailableException("No account present to deposit the amount"));
			
			if(amount<=0) {
				throw new InvalidDataException("AMOUNT must be greater then 0");
			}
			
			if(amount<= account.getBalance()) {
				account.setBalance(account.getBalance()-amount);
			}
			else {
				throw new InvalidDataException("insufficient balance");
			}
			accountRepository.save(account);
			ResponseStructure<Account> res=new ResponseStructure<>();
			 res.setStatusCode(HttpStatus.OK.value());
			 res.setMessage("Amount withdraw successfull");
		   res.setData(account);
			
			return res;
			
			
		}
		
		//transfer
		public ResponseStructure<Account> transfer(Long senderAccountNumber, Double amount, Long receiverAccountNumber) throws NoRecordAvailableException {
		Account senderAccount=accountRepository.findByAccountNumber(senderAccountNumber).orElseThrow(()->new NoRecordAvailableException("sender Account not present "));
		Account receiverAccount=accountRepository.findByAccountNumber(receiverAccountNumber).orElseThrow(()->
		new NoRecordAvailableException("receiver account not present "));
		
		
		 if (senderAccountNumber.equals(receiverAccountNumber)) {
		        throw new InvalidDataException(
		                "Sender and receiver accounts cannot be same");
		    }
		 
		if(amount<=0) {
			throw new InvalidDataException("AMOUNT must be greater then 0");
		}
		
		if(amount>senderAccount.getBalance()) {
			throw new InvalidDataException("INSUFFICIENT BALANCE");
		}
		else {
			senderAccount.setBalance(senderAccount.getBalance()-amount);
			receiverAccount.setBalance(receiverAccount.getBalance()+amount);
		}
		accountRepository.save(senderAccount);
		accountRepository.save(receiverAccount);
		
		ResponseStructure<Account> res=new ResponseStructure<>();
		 res.setStatusCode(HttpStatus.OK.value());
		 res.setMessage("Amount transfer successfull");
	   res.setData(senderAccount);
		
		return res;
		
		}
	}
	
	
	

