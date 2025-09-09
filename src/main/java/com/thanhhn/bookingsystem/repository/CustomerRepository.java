package com.thanhhn.bookingsystem.repository;

import com.thanhhn.bookingsystem.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}