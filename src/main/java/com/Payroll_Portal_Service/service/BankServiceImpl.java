package com.Payroll_Portal_Service.service;

import com.Payroll_Portal_Service.client.IfscClient;
import com.Payroll_Portal_Service.entity.BankAccountDetails;
import com.Payroll_Portal_Service.exceptions.EmployeeAlreadyExistsException;
import com.Payroll_Portal_Service.exceptions.MissingFieldsException;
import com.Payroll_Portal_Service.exceptions.UnauthorizedException;
import com.Payroll_Portal_Service.exceptions.UserDoesNotExistsException;
import com.Payroll_Portal_Service.repositories.BankRepository;
import io.micrometer.common.util.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.stream.Stream;

@Service
public class BankServiceImpl implements BankService{
    @Autowired
    BankRepository bankRepository;

    @Autowired
    private IfscClient ifscClient;

    private void validate(BankAccountDetails d) {
        if (Stream.of(
                d.getEmployeeId(),
                d.getAccountNumber(),
                d.getBankName(),
                d.getIfscCode(),
                d.getAccountHolderName()
        ).anyMatch(StringUtils::isEmpty)) {
            throw new MissingFieldsException("Missing mandatory fields");
        }
    }

    @Override
    public void addUser(BankAccountDetails details) {
        if(bankRepository.existsById(details.getEmployeeId())){
            throw new EmployeeAlreadyExistsException("Employee already exists!!");
        }
        // validate details
        validate(details);

        // validate ifsc code
        ifscClient.validateIfsc(details.getIfscCode());

        //save the details
        bankRepository.save(details);
    }

    @Override

    public void updateUser(BankAccountDetails details, String role) {
        if(!role.equals("Admin")){
            throw  new UnauthorizedException("Unauthorized");
        }
        if(!bankRepository.existsById(details.getEmployeeId())){
            throw new UserDoesNotExistsException("User does not exist");
        }
        bankRepository.save(details);
    }


}
