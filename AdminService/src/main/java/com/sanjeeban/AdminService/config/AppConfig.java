package com.sanjeeban.AdminService.config;


import com.sanjeeban.AdminService.dtos.ShowAdminDto;
import com.sanjeeban.AdminService.entities.Admin;
import org.modelmapper.ModelMapper;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
public class AppConfig {

    @Bean
    public ModelMapper modelMapper() {
        ModelMapper modelMapper = new ModelMapper();

        modelMapper.typeMap(Admin.class, ShowAdminDto.class).addMappings(mapper -> {
            mapper.map(src -> src.getAdminId(), ShowAdminDto::setAdminId);
            mapper.map(src -> src.getEmail(), ShowAdminDto::setEmail);
            mapper.map(src -> src.getUsername(),ShowAdminDto::setUsername);
        });

        return modelMapper;
    }

    @Bean
    public RestClient restClient(){
        return RestClient.builder().build();
    }

}
