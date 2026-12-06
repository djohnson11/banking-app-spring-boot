package banking.service;
import org.springframework.stereotype.Service;
import java.util.*;
import banking.controller.dto.AccountDto;
import banking.entity.Account;
import banking.mapper.AccountMapper;
import banking.repository.AccountRepository;

@Service
public class AccountServiceImpl implements AccountService{
	
	private AccountRepository accountRepository;
	
	public AccountServiceImpl(AccountRepository accountRepository){
		this.accountRepository = accountRepository;
	}
	
	@Override
	public AccountDto createAccount(AccountDto accountDto) {
		
		Account account = AccountMapper.mapToAccount(accountDto);
		
		Account savedAccount = accountRepository.save(account);
		
		return AccountMapper.mapToAccountDto(savedAccount);
	}
	
	@Override
	public List<AccountDto> getAllAccounts(){
		
		List<Account> accounts= accountRepository.findAll();
		
		return accounts.stream()
		.map(AccountMapper::mapToAccountDto)
		.toList();
	}
	
	@Override
	
	public AccountDto getAccountById(Long id) {

	    Account account = accountRepository.findById(id)
	            .orElseThrow(() -> new RuntimeException("Account not found"));

	    return AccountMapper.mapToAccountDto(account);
	}
	
	@Override
	
	public AccountDto updateAccount(Long id, AccountDto accountDto) {
		
		Account account = accountRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Account not found"));
		
		account.setAccountHolderName(accountDto.getAccountHolderName());
		account.setBalance(accountDto.getBalance());
		
		Account updatedAccount = accountRepository.save(account);
		return AccountMapper.mapToAccountDto(updatedAccount);
	}
	
	@Override
	
	public void deleteAccount (Long id) {
		
		Account account = accountRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Account not found"));
		
		accountRepository.delete(account);
	}
}
