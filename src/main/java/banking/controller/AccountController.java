package banking.controller;

import java.util.List;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import banking.controller.dto.AccountDto;
import banking.service.AccountService;

@RestController
@RequestMapping("/api/accounts")
public class AccountController {

	private AccountService accountService;
	
	public AccountController(AccountService accountService) {
		this.accountService =accountService;
	}
	
	//add account REST API
	@PostMapping
	public ResponseEntity<AccountDto> addAccount(@RequestBody AccountDto accountDto){
		return new ResponseEntity<>(accountService.createAccount(accountDto), HttpStatus.CREATED);
		}
	
	@GetMapping
	public ResponseEntity<List<AccountDto>> getAllAccounts(){
		return ResponseEntity.ok(accountService.getAllAccounts());
	}
	@GetMapping("/{id}")
	
	public ResponseEntity<AccountDto> getAccountById(
			@PathVariable ("id") Long id){
		
		AccountDto accountDto = accountService.getAccountById(id);
		
		return ResponseEntity.ok(accountDto);
	}
	
	@PutMapping("/{id}")
	
	public ResponseEntity<AccountDto> updateAccount(
			@PathVariable("id") Long id,
			@RequestBody AccountDto accountDto){
		
		AccountDto updatedAccount = accountService.updateAccount(id, accountDto);
		
		return ResponseEntity.ok(updatedAccount);
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteAccount(@PathVariable("id") Long id){
		accountService.deleteAccount(id);
		
		return ResponseEntity.noContent().build();
	}
	
	}

