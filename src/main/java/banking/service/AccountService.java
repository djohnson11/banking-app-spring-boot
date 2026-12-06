package banking.service;

import java.util.*;
import banking.controller.dto.AccountDto;

public interface AccountService {
	
	AccountDto createAccount(AccountDto accountDto);
	
	List<AccountDto> getAllAccounts();
	
	AccountDto getAccountById( Long id);
	
	AccountDto updateAccount (Long id, AccountDto accountDto);
	
	void deleteAccount (Long id);
}

