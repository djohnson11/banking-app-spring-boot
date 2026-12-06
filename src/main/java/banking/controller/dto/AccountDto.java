package banking.controller.dto;
import lombok.AllArgsConstructor;
import lombok.Data;


@Data
@AllArgsConstructor
public class AccountDto {
	private Long id;
	private String accountHolderName;
	private double balance;
	
	public AccountDto(){
	}
	
	public AccountDto(Long id, String accountHolderName, double balance) {
		this.id=id;
		this.accountHolderName=accountHolderName;
		this.balance=balance;
	}
	
	public Long getId() {
		return id;
	}
	
	public String getAccountHolderName() {
		return accountHolderName;
	}
	
	public double getBalance() {
		return balance;
	}
	
	public void setId(Long id) {
		this.id=id;
	}
	
	public void setaccountHolderName(String accountHolderName) {
		this.accountHolderName=accountHolderName;
	}
	
	public void setbalance( double balance) {
		this.balance=balance;
	}
}
