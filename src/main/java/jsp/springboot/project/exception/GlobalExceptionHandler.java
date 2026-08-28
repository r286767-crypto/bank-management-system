package jsp.springboot.project.exception;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import jsp.springboot.project.dto.ResponseStructure;


@ControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(DataIntegrityViolationException.class)
	public ResponseEntity<ResponseStructure<String>> handleDIVE(DataIntegrityViolationException e)
	   {
		   ResponseStructure<String> res = new ResponseStructure<>();
		   res.setStatusCode(HttpStatus.NOT_FOUND.value());
		   res.setMessage("ifsc or Account Number orcontact or pincode must be unique");
		   res.setData("Failure");
		   
		   return new ResponseEntity<> (res,HttpStatus.NOT_FOUND);
	   }
	
	
	@ExceptionHandler(InvalidDataException.class)
	 public ResponseEntity<ResponseStructure<String>> handleIDE(InvalidDataException e)
	   {
		   ResponseStructure<String> res = new ResponseStructure<>();
		   res.setStatusCode(HttpStatus.NOT_FOUND.value());
		   res.setMessage(e.getMessage());
		   res.setData("Failure");
		   
		   return new ResponseEntity<> (res,HttpStatus.NOT_FOUND);
	   }
	 

	
	@ExceptionHandler(IdNotFoundException.class)
	 public ResponseEntity<ResponseStructure<String>> handleINFE(IdNotFoundException e)
	   {
		   ResponseStructure<String> res = new ResponseStructure<>();
		   res.setStatusCode(HttpStatus.NOT_FOUND.value());
		   res.setMessage(e.getMessage());
		   res.setData("Failure");
		   
		   return new ResponseEntity<> (res,HttpStatus.NOT_FOUND);
	   }

	@ExceptionHandler(NoRecordAvailableException.class)
	public ResponseEntity<ResponseStructure<String>> handleINFE(NoRecordAvailableException e)
	   {
		   ResponseStructure<String> res = new ResponseStructure<>();
		   res.setStatusCode(HttpStatus.NOT_FOUND.value());
		   res.setMessage(e.getMessage());
		   res.setData("Failure");
		   
		   return new ResponseEntity<> (res,HttpStatus.NOT_FOUND);
	   }
}
