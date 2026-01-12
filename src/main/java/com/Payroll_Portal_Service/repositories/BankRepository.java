package com.Payroll_Portal_Service.repositories;

import com.Payroll_Portal_Service.entity.BankAccountDetails;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BankRepository extends JpaRepository<BankAccountDetails,String> {

}
