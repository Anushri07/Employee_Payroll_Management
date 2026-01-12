package com.Payroll_Portal_Service.controller;

import com.Payroll_Portal_Service.entity.BankAccountDetails;
import com.Payroll_Portal_Service.service.BankService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/bank")
public class BankController {

    @Autowired
    BankService bankService;

    @PostMapping("/add")
    public ResponseEntity<String> add(@RequestBody BankAccountDetails details){
        bankService.addUser(details);
        return ResponseEntity.ok("User added Successfully!!");
    }

    @PostMapping("/update")
    public ResponseEntity<String> update(@RequestBody BankAccountDetails details,
                                         @RequestHeader("role") String role){
        bankService.updateUser(details,role);
        return ResponseEntity.ok("User updated Successfully !!");
    }





}
