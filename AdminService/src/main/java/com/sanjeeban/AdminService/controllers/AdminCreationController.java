package com.sanjeeban.AdminService.controllers;


import com.sanjeeban.AdminService.dtos.ShowAdminDto;
import com.sanjeeban.AdminService.services.AdminCreationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminCreationController {

    private final AdminCreationService adminCreationService;

    @Autowired
    public AdminCreationController(AdminCreationService adminCreationService){
        this.adminCreationService = adminCreationService;
    }


    @GetMapping(path = "/showAdmins", produces = "application/json")
    public List<ShowAdminDto> showAllAdmins() {
        List<ShowAdminDto> response = new ArrayList<>();
        try{
            response = adminCreationService.getAllAdminsInfo();
        }catch (Exception e){
            e.printStackTrace();
        }

        return response;
    }

}
