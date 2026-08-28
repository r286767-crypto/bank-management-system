package jsp.springboot.project.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.project.dto.ResponseStructure;
import jsp.springboot.project.entity.Address;
import jsp.springboot.project.entity.Bank;
import jsp.springboot.project.exception.NoRecordAvailableException;
import jsp.springboot.project.service.BankService;

@RestController
public class BankController {

    @Autowired
    private BankService bankService;
    
    
    //save bank
    @PostMapping("/bank")
    public ResponseEntity<ResponseStructure<Bank>> saveBank(@RequestBody Bank bank){
    	return new ResponseEntity<>(bankService.saveBank(bank),HttpStatus.OK);
    }
    
    

	@GetMapping("/bank")
	public ResponseEntity<ResponseStructure<List<Bank>>> getAllBanks(){
	return new ResponseEntity<>(bankService.getAllBanks(),HttpStatus.OK);
	}
	
	
	@GetMapping("/bank/{id}")
	public ResponseEntity<ResponseStructure<Optional<Bank>>> getBankById(@PathVariable Integer id){
	return new ResponseEntity<>(bankService.getBankById(id),HttpStatus.OK);
	}
	


    @DeleteMapping("/bank/{id}")
    	public ResponseEntity<ResponseStructure<String>> DeleteBank(@PathVariable Integer id) {
    				return new ResponseEntity<>(bankService.DeleteBank(id),HttpStatus.OK);
    			}
   
  
//pagination and sorting
		@GetMapping("/bank/page/{pageNumber}/{pageSize}/{fieldName}")
		public ResponseEntity<ResponseStructure<Page<Bank>>> getByPaginationAndSorting(@PathVariable int  pageNumber, @PathVariable int pageSize,@PathVariable String fieldName)
				throws NoRecordAvailableException {
		return new ResponseEntity<>(bankService.getByPaginationAndSorting(pageNumber, pageSize,fieldName), HttpStatus.OK);
				}
		
		
	
//Get by ifsc code
		@GetMapping("/bank/ifsc/{ifsc}")
		public ResponseEntity<ResponseStructure<Bank>> getByIfscCode(@PathVariable String ifsc) throws NoRecordAvailableException{
			return new ResponseEntity<>(bankService.getByIfscCode(ifsc),HttpStatus.OK);
		}
		
//get by address	
		@GetMapping("/bank/address/{address}")
		public ResponseEntity<ResponseStructure<Bank>> getByAddress(@PathVariable Integer address) throws NoRecordAvailableException{
			return new ResponseEntity<>(bankService.getByAddress(address),HttpStatus.OK);
		}
		

		//get by city
		@GetMapping("/bank/city/{city}")
		public ResponseEntity<ResponseStructure<List<Bank>>> getByCity(@PathVariable String city) throws NoRecordAvailableException{
			return new ResponseEntity<>(bankService.getByCity(city),HttpStatus.OK);
		}
		

		//get by contact number
		@GetMapping("/bank/contact/{contact}")
		public ResponseEntity<ResponseStructure<Bank>> getByContact(@PathVariable Long contact) throws NoRecordAvailableException{
			return new ResponseEntity<>(bankService.getByContact(contact),HttpStatus.OK);
		}
}
    
