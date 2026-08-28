package jsp.springboot.project.controller;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import jsp.springboot.project.dto.ResponseStructure;
import jsp.springboot.project.entity.Address;
import jsp.springboot.project.exception.NoRecordAvailableException;
import jsp.springboot.project.service.AddressService;

@RestController
public class AddressController {
	
	 @Autowired
	    private AddressService addressService;
	 
	 //get by address id
	 @GetMapping("/address/{id}")
	public ResponseEntity<ResponseStructure<Optional<Address>>> getAddressById(@PathVariable Integer id){
		 return new ResponseEntity<>(addressService.getAddressById(id),HttpStatus.OK);
	 }

	 
	 //update using patch
	 @PatchMapping("/address/{id}")
		public ResponseEntity<ResponseStructure<Address>> updateRecord(@PathVariable Integer id, @RequestBody Map<String, Object> data) {
		        return new ResponseEntity<>(addressService.updateRecord(id, data),HttpStatus.OK);
			}
	 
	 
	 //get address by bank id
	 @GetMapping("/address/bank/{bankid}")
	 public ResponseEntity<ResponseStructure<Address>> getAddressByBank(@PathVariable Integer bankid) throws NoRecordAvailableException{
		 return new ResponseEntity<>(addressService.getByBankId(bankid),HttpStatus.OK);
	 }
	 
		
	 
	 //get address by city
	 @GetMapping("/address/city/{city}")
	 public ResponseEntity<ResponseStructure<List<Address>>> getAddressByCity(@PathVariable String city) throws NoRecordAvailableException{
		 return new ResponseEntity<>(addressService.getByCity(city),HttpStatus.OK);
	 }
	 
	 
	 
	 //get address by city and street
	 @GetMapping("/address/city/{city}/street/{street}")
	 public ResponseEntity<ResponseStructure<List<Address>>> getAddressByCityAndStreet(@PathVariable String city , @PathVariable String street) 
			 throws NoRecordAvailableException{
		 return new ResponseEntity<>(addressService.getByCityAndStreet(city,street),HttpStatus.OK);
	 }
	 
	 
}
