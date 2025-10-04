package com.offcl.external_api.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.offcl.external_api.dto.UserDto;

@Service
public class UserService {
private static final String  BASE_URL = "https://jsonplaceholder.typicode.com/users";

private RestTemplate restTemplate = new RestTemplate();



public List<UserDto> getAllUsers(){
	ResponseEntity<UserDto[]> response =  restTemplate.getForEntity(BASE_URL, UserDto[].class);
	return  Arrays.asList(response.getBody());
}



public UserDto getUserById(Long id) {
    return restTemplate.getForObject(BASE_URL + "/" + id, UserDto.class);
}


public UserDto createUser(UserDto user) {
    return restTemplate.postForObject(BASE_URL, user, UserDto.class);
}

public String deleteUser(Long id) {
     restTemplate.delete(BASE_URL + "/" + id);
     
     return "Deleted";
}


}
