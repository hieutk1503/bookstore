package com.bht.bookstore.config;

import com.bht.bookstore.entity.AccountType;
import com.bht.bookstore.repository.AccountTypeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final AccountTypeRepository accountTypeRepository;

    @Override
    public void run(String... args) {
        ensureAccountType(1, "Quan tri vien");
        ensureAccountType(2, "Nhan vien");
        ensureAccountType(3, "Thanh vien");
    }

    private void ensureAccountType(Integer id, String name) {
        if (accountTypeRepository.existsById(id)) {
            return;
        }
        AccountType accountType = new AccountType();
        accountType.setAccountTypeId(id);
        accountType.setAccountTypeName(name);
        accountTypeRepository.save(accountType);
    }
}
