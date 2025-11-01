package com.sanjeeban.AdminService.services;


import com.sanjeeban.AdminService.dtos.ShowAdminDto;
import com.sanjeeban.AdminService.entities.Admin;
import com.sanjeeban.AdminService.repositories.AdminRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class AdminCreationService {

    private AdminRepository adminRepository;
    private ModelMapper modelMapper;

    @Autowired
    public AdminCreationService(AdminRepository adminRepository, ModelMapper modelMapper){
        this.adminRepository = adminRepository;
        this.modelMapper = modelMapper;
    }

    public List<ShowAdminDto> getAllAdminsInfo() {
        List<ShowAdminDto> response = new ArrayList<>();
        try{
            Optional<List<Admin>> listOfAllAdmins = adminRepository.getAllAdmins();
            if(listOfAllAdmins.isPresent()){
                for(Admin admin : listOfAllAdmins.get()){
                    ShowAdminDto currAdmin = new ShowAdminDto();
                    currAdmin = modelMapper.map(admin, ShowAdminDto.class);
                    response.add(currAdmin);
                }
            }

        }catch(Exception e){
            e.printStackTrace();
        }
        return response;
    }
}
