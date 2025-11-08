package com.sanjeeban.AdminService.controllers;


import com.sanjeeban.AdminService.clients.StudentFeignClient;
import com.sanjeeban.AdminService.dtos.ShowAdminDto;
import com.sanjeeban.AdminService.services.AdminCreationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;

import java.net.URI;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminCreationController {

    private final AdminCreationService adminCreationService;
    private final DiscoveryClient discoveryClient;
    private final RestClient restClient;
    private final StudentFeignClient studentFeignClient;

    @Autowired
    public AdminCreationController(AdminCreationService adminCreationService, DiscoveryClient discoveryClient, RestClient restClient, StudentFeignClient studentFeignClient){
        this.adminCreationService = adminCreationService;
        this.discoveryClient = discoveryClient;
        this.restClient = restClient;
        this.studentFeignClient = studentFeignClient;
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

    @GetMapping(path="/contactStudent")
    public String helloStudent(){
//        ServiceInstance studentService = discoveryClient.getInstances("StudentService").get(0);
//        URI uri = URI.create(studentService.getUri().toString() + "/student/helloStudent");
//        System.out.println("Student Service URI: " + studentService.getUri());
//
//        String response = restClient.get()
//                .uri(uri)
//                .retrieve()
//                .body(String.class);
        return studentFeignClient.helloStudents();
    }


}
