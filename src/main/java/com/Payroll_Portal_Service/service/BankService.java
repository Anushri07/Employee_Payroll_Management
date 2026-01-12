package com.Payroll_Portal_Service.service;

import com.Payroll_Portal_Service.entity.BankAccountDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankService {

    public void addUser(BankAccountDetails details);
    public void updateUser(BankAccountDetails details,String role);
}
