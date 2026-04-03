package jpa.basic.distributedlock.domain;

import jpa.basic.distributedlock.common.entity.Account;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
}