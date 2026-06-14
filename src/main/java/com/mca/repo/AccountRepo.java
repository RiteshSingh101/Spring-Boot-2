package com.mca.repo;

import org.springframework.data.jpa.repository.JpaRepository;

import com.mca.entity.Account;

public interface AccountRepo extends JpaRepository<Account, Long> {

}
