package jsp.springboot.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import jsp.springboot.project.dto.ResponseStructure;
import jsp.springboot.project.entity.Address;
import jsp.springboot.project.entity.Bank;
import jsp.springboot.project.exception.IdNotFoundException;
import jsp.springboot.project.exception.InvalidDataException;
import jsp.springboot.project.exception.NoRecordAvailableException;
import jsp.springboot.project.repository.AddressRepository;
import jsp.springboot.project.repository.BankRepository;

@Service
public class BankService {

	@Autowired
	private BankRepository bankRepository;

	@Autowired
	private AddressRepository addressRepository;
    
    
    //save bank
    public ResponseStructure<Bank> saveBank(@RequestBody Bank bank) {
    	
    	   if (bank.getAddress() == null) {
    	        throw new InvalidDataException("Bank must have an address");
    	    }

        String contactString = bank.getContact().toString();

        if (contactString.length() != 10) {
            throw new InvalidDataException(
                    "Contact must contain exactly 10 digits");
        }
        

        String pincodeString = bank.getAddress().getPincode().toString();

        if (pincodeString.length() != 6) {
            throw new InvalidDataException(
                    "Pincode must contain exactly 6 digits");
        }
      
        Address address = addressRepository.save(bank.getAddress());

       
        bank.setAddress(address);
        
		Bank b = bankRepository.save(bank);
		ResponseStructure<Bank> res = new ResponseStructure<>();
		res.setStatusCode(201);
		res.setMessage("bank record saved successfully");
		res.setData(b);
		return res;
	}

    
    //get all bank
    public ResponseStructure<List<Bank>> getAllBanks() {
    	List<Bank> fetchBank = bankRepository.findAll();
		ResponseStructure<List<Bank>> res = new ResponseStructure<>();
		if (fetchBank.isEmpty()) {
			throw new IdNotFoundException("Database does not contain any data");
			// res.setStatusCode(HttpStatus.NOT_FOUND.value());
			// res.setMessage("Database does not contain any data");
			// return new ResponseEntity<>(res,HttpStatus.NOT_FOUND);
		} 
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("all records fetched");
			res.setData(fetchBank);
			return res;
		}
	}

//get by id
	public ResponseStructure<Optional<Bank>> getBankById(@PathVariable Integer id) {
			ResponseStructure<Optional<Bank>> res = new ResponseStructure<Optional<Bank>>();
			Optional<Bank> opt = bankRepository.findById(id);
			if (opt.isPresent()) {
				res.setStatusCode(200);
				res.setMessage("Book record fetched");
				res.setData(opt);
				return res;
			} else {
				throw new IdNotFoundException("id does not exist");
				// res.setStatusCode(404);
				// res.setMessage("not found");
				// res.setData(opt);
				// return new ResponseEntity<>(res,HttpStatus.NOT_FOUND);
			}
	}

//delete
	public ResponseStructure<String> DeleteBank(Integer id) {
		Optional<Bank> opt = bankRepository.findById(id);
		ResponseStructure<String> res = new ResponseStructure<>();
		
		if (opt.isPresent()) {
			if (!opt.get().getAccounts().isEmpty()) {
			    throw new InvalidDataException( "Bank cannot be deleted because it has active accounts");
			}
			
			bankRepository.delete(opt.get());
			//addressRepository.delete(opt.get().getAddress());
			
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("Data Got Deleted Successfully");
			res.setData("Success");
			return res;
			}
		else {
		throw new IdNotFoundException("id does not exist");
    }
		}



//Get bank by pagination and sorting
public ResponseStructure<Page<Bank>> getByPaginationAndSorting(int pageNumber, int pageSize,  String field) throws NoRecordAvailableException {
	Page<Bank> page=bankRepository.findAll(PageRequest.of(pageNumber, pageSize, Sort.by(field).ascending()));
	ResponseStructure<Page<Bank>> res=new ResponseStructure<>();
	if(page.isEmpty()) {
		throw new NoRecordAvailableException("page is empty");
	}
	else {
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("Records of Page Number:" +pageNumber +"are sorted and retrived");
		res.setData(page);
		return res;
	}
}

//get by ifsc
public ResponseStructure<Bank> getByIfscCode(String ifsc) throws NoRecordAvailableException {
	Bank bank=bankRepository.findByIfsc(ifsc).orElseThrow(() -> new NoRecordAvailableException("bank record with ifsc - " + ifsc +" not found"));
	ResponseStructure<Bank> res=new ResponseStructure<Bank>();
	res.setStatusCode(HttpStatus.OK.value());
	res.setMessage(" bank record fetched ");
	res.setData(bank);
	return res;
}


//get by address
public ResponseStructure<Bank> getByAddress(Integer addressId) throws NoRecordAvailableException {
	Address address=addressRepository.findById(addressId).orElseThrow(()->   new NoRecordAvailableException("Address not found"));
	Bank bank=bankRepository.findByAddress(address).orElseThrow(() -> new NoRecordAvailableException("bank record with address id - " + addressId +" not found"));
	ResponseStructure<Bank> res=new ResponseStructure<Bank>();
	res.setStatusCode(HttpStatus.OK.value());
	res.setMessage(" bank record fetched ");
	res.setData(bank);
	return res;
}


//get by city
public ResponseStructure<List<Bank>> getByCity(String city) throws NoRecordAvailableException {
	ResponseStructure<List<Bank>> res = new ResponseStructure<>();
	List<Bank> banks = bankRepository.getByCity(city);
	if (banks.isEmpty()) {
		throw new NoRecordAvailableException("No Bank are Available");
	} else {
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("the available bank records fetched successfully");
		res.setData(banks);
		return res;

	}
}


//get by contact number 
public ResponseStructure<Bank> getByContact(Long contact) throws NoRecordAvailableException {
	ResponseStructure<Bank> res = new ResponseStructure<>();
	Bank banks = bankRepository.getByContact(contact);
	if (banks==null) {
		throw new NoRecordAvailableException("No Bank are Available");
	} else {
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("the available bank records fetched successfully");
		res.setData(banks);
		return res;

}
}

}



