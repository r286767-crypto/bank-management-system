package jsp.springboot.project.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jsp.springboot.project.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;



@Entity
@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor

public class Account {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
		private Integer accountId;
		@Column(unique=true)
		private Long accountNumber;
		private String accountHolderName;
		@Enumerated(EnumType.STRING)
		private AccountType accountType;
	
		private Double balance;	
		
		
		@ManyToOne
		@JoinColumn
		private Bank bank;
		
}
