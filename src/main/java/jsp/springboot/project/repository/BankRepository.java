package jsp.springboot.project.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import jsp.springboot.project.entity.Address;
import jsp.springboot.project.entity.Bank;

public interface BankRepository extends JpaRepository<Bank,Integer> {

	Optional<Bank> findByIfsc(String ifsc);


	Optional<Bank> findByAddress(Address address);


	//fetch_op_using_@Query_annotaion
		@Query("select b from Bank b where b.address.city=?1")
		List<Bank> getByCity(String city);

//fetch operation using @Query annotation
		@Query  ("select b from Bank b where b.contact=?1")
		Bank getByContact(Long contact);
}
