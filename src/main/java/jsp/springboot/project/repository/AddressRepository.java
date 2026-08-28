package jsp.springboot.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.springboot.project.entity.Address;


public interface AddressRepository extends JpaRepository<Address,Integer> {

	
	@Query("select a from Address a where a.bank.bankId = ?1")
	Optional<Address> findByBankId(Integer bankId);

   @Query("select a from Address a where a.city=?1")
	List<Address> findByCity(String city);

   @Query("select a from Address a where a.city=?1 and a.street=?2")
   List<Address> findByCityAndStreet(String city, String street);
}
