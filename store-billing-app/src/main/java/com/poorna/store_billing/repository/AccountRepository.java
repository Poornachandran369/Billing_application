package com.poorna.store_billing.repository;

import com.poorna.store_billing.model.Account;
import com.poorna.store_billing.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountRepository extends JpaRepository<Account, Long> {
}
