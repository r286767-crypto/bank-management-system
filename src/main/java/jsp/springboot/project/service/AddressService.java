package jsp.springboot.project.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import jsp.springboot.project.dto.ResponseStructure;
import jsp.springboot.project.entity.Address;
import jsp.springboot.project.entity.Bank;
import jsp.springboot.project.exception.IdNotFoundException;
import jsp.springboot.project.exception.NoRecordAvailableException;
import jsp.springboot.project.repository.AddressRepository;
import jsp.springboot.project.repository.BankRepository;

@Service
public class AddressService {
	@Autowired
	private BankRepository bankRepository;

	@Autowired
	private AddressRepository addressRepository;

	//get by id
	public ResponseStructure<Optional<Address>> getAddressById(Integer id) {
		ResponseStructure<Optional<Address>> res = new ResponseStructure<Optional<Address>>();
		Optional<Address> opt = addressRepository.findById(id);
		if (opt.isPresent()) {
			res.setStatusCode(200);
			res.setMessage("Address record fetched");
			res.setData(opt);
			return res;
		} else {
			throw new IdNotFoundException("id does not exist");
}
	}
	
//update using patch
	public ResponseStructure<Address> updateRecord(@PathVariable Integer id, @RequestBody Map<String, Object> data) {
		Optional<Address> opt = addressRepository.findById(id);
		ResponseStructure<Address> res = new ResponseStructure<>();

		if (opt.isPresent()) {
			Address address = opt.get();

			for (Map.Entry<String, Object> entry : data.entrySet()) {
				String key = entry.getKey();
				Object value = entry.getValue();

				switch (key) {
				case "city":
					address.setCity((String) value);
					break;
				case "pincode":
					address.setPincode((Integer) value);
					break;
				case "street":
					address.setStreet((String) value);
					break;
				case "state":
					address.setState((String) value);
					break;
				

				}
			}
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("address record updated ");
			res.setData(addressRepository.save(address));
			return res;
		} else
			res.setStatusCode(HttpStatus.NOT_FOUND.value());
		res.setMessage("ID does not exist in DataBase");

		return res;
	}
	
	
	//get address by bank
	public ResponseStructure<Address> getByBankId(@PathVariable Integer bankid) throws NoRecordAvailableException{
		
		ResponseStructure<Address>res = new ResponseStructure<Address>();
		Address address = addressRepository.findByBankId(bankid).orElseThrow(()->new NoRecordAvailableException("Bank with id "+bankid+" not found"));
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("address found");
		res.setData(address);
		return res;
		
		
	}

	//get address by city 
	public  ResponseStructure<List<Address>> getByCity(@PathVariable String city) throws NoRecordAvailableException {
		ResponseStructure<List<Address>>res = new ResponseStructure<>();
		List<Address> address=addressRepository.findByCity(city);
		if(address.isEmpty())
throw new NoRecordAvailableException("Bank with city"+city+"not found");
		else {
		res.setStatusCode(HttpStatus.OK.value());
		res.setMessage("address found");
		res.setData(address);
		return res;
	}}

	
	//get address by city and street
	public ResponseStructure<List<Address>> getByCityAndStreet(String city, String street) throws NoRecordAvailableException {
		ResponseStructure<List<Address>> res =new ResponseStructure<List<Address>>();
		List<Address> address=addressRepository.findByCityAndStreet(city,street);
		if(address.isEmpty()) throw new NoRecordAvailableException("Bank with city "+city+" and street  "+street+" not found");
		else {
			res.setStatusCode(HttpStatus.OK.value());
			res.setMessage("address found");
			res.setData(address);
			return res;
		}
	}
	
	

}
