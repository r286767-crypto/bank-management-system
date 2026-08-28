package jsp.springboot.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.project.dto.ResponseStructure;
import jsp.springboot.project.entity.Account;
import jsp.springboot.project.enums.AccountType;
import jsp.springboot.project.exception.NoRecordAvailableException;
import jsp.springboot.project.service.AccountService;
import jsp.springboot.project.service.BankService;


@RestController
public class AccountController {

	 @Autowired
	    private AccountService accountService;
	    
	    
	    //save bank
	    @PostMapping("/account")
	    public ResponseEntity<ResponseStructure<Account>> saveAccount(@RequestBody Account account){
	    	return new ResponseEntity<>(accountService.saveAccount(account),HttpStatus.CREATED);
	    }
	    
	    
	    
	    //get all acc
	    @GetMapping("/account/all")
	    public ResponseEntity<ResponseStructure<List<Account>>> getAllAccount() throws NoRecordAvailableException{
	    	return new ResponseEntity<>(accountService.getAllAccount(),HttpStatus.OK);
	    }
	    
	    
	    //get account by id
	    @GetMapping("/account/{id}")
	    public ResponseEntity<ResponseStructure<Account>> getAccountById(@PathVariable Integer id) throws NoRecordAvailableException{
	    	return new ResponseEntity<>(accountService.getAccountById(id),HttpStatus.OK);
	    }
	    
	    
	    //delete 
	    @DeleteMapping("/account/{id}")
	    public ResponseEntity<ResponseStructure<String>> deleteAccount(@PathVariable Integer id) throws NoRecordAvailableException{
	    	return new ResponseEntity<>(accountService.DeleteAccount(id),HttpStatus.OK);
	    }
	    
	    
	    //get acc by bank
	    @GetMapping("/account/bank/{bankid}")
	    public ResponseEntity<ResponseStructure<List<Account>>> getAccountByBank(@PathVariable Integer bankid) throws NoRecordAvailableException{
	    	return new ResponseEntity<>(accountService.getAccountByBank(bankid),HttpStatus.OK);
	    }
	
	    
	    //get acc by acctype
	    @GetMapping("/account/accountType/{accountType}")
	    public ResponseEntity<ResponseStructure<List<Account>>> getAccountByAccountType(@PathVariable AccountType accountType) throws NoRecordAvailableException{
	    	return new ResponseEntity<>(accountService.getAccountByType(accountType),HttpStatus.OK);
	    }
	    
	    
	    //get acc by balance>value
	    @GetMapping("/account/balance/{balanceValue}")
	    public ResponseEntity<ResponseStructure<List<Account>>> getAccountByBalance(@PathVariable Double balanceValue) throws NoRecordAvailableException{
	    return new ResponseEntity<>(accountService.getAccountByBalance(balanceValue),HttpStatus.OK);
}
	    
	    
	    
	  //get acc by ACC NUMBER
	    @GetMapping("/account/accountNumber/{accountNumber}")
	    public ResponseEntity<ResponseStructure<Account>> getAccountByAccountNumber(@PathVariable Long accountNumber) throws NoRecordAvailableException{
	    return new ResponseEntity<>(accountService.getAccountByAccountNumber(accountNumber),HttpStatus.OK);
}
	    
	    
	    //by sorting
	    @GetMapping("/account/sort/{fieldName}")
		public ResponseEntity<ResponseStructure<List<Account>>> getBySorting(@PathVariable String fieldName) throws NoRecordAvailableException {
			return new ResponseEntity<>(accountService.getBySorting(fieldName), HttpStatus.OK);
		}
	    
	    
	    //deposit
	    @PostMapping("/account/deposit/{accountNumber}/{amount}")
	    public ResponseEntity<ResponseStructure<Account>> deposit(@PathVariable Long accountNumber,@PathVariable Double amount) throws NoRecordAvailableException{
	    	return new ResponseEntity<>(accountService.deposit(accountNumber,amount),HttpStatus.OK);
	    }
	    
	    
	    //withdraw
	    @PostMapping("/account/withdraw/{accountNumber}/{amount}")
	    public ResponseEntity<ResponseStructure<Account>> withdraw(@PathVariable Long accountNumber,@PathVariable Double amount) throws NoRecordAvailableException{
	    	return new ResponseEntity<>(accountService.withdraw(accountNumber,amount),HttpStatus.OK);
	    }
	    
	    
	    //transfer
	    @PostMapping("/account/transfer/{senderAccountNumber}/{amount}/{receiverAccountNumber}")
	    public ResponseEntity<ResponseStructure<Account>> withdraw(@PathVariable Long senderAccountNumber,@PathVariable Double amount
	    		,@PathVariable Long receiverAccountNumber) throws NoRecordAvailableException{
	    	return new ResponseEntity<>(accountService.transfer(senderAccountNumber,amount,receiverAccountNumber),HttpStatus.OK);
	    }
}
