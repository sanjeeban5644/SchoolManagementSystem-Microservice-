package com.sanjeeban.AdminService.clients;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name="StudentService",path="/student")
public interface StudentFeignClient {


    @GetMapping("/helloStudent")
    String helloStudents();

}
