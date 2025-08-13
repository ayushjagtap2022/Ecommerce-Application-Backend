package com.app.ecom.service;

import com.app.ecom.dto.AddressDto;
import com.app.ecom.dto.UserRequest;
import com.app.ecom.dto.UserResponse;
import com.app.ecom.model.Address;
import com.app.ecom.model.User;
import com.app.ecom.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class UserService {
    private final UserRepository userRepository;

    UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserResponse> fetchAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToUserResponse)
                .collect(Collectors.toList());
    }

    public String addUser(UserRequest userRequest) {
User user = new User();
UpdateUserFromRequest(user,userRequest);
         userRepository.save(user);
         return "User created Successfully";
    }


    public Optional<UserResponse> fetchUser(Long id) {

        return userRepository.findById(id).map(this::mapToUserResponse);
    }


    public UserResponse updateUser(Long id, UserRequest updatedUserRequest) {

        return userRepository.findById(id)
                .map(existingUser -> {
                    UpdateUserFromRequest(existingUser,updatedUserRequest);
                    return mapToUserResponse(userRepository.save(existingUser));
                })
                .orElse(null);
    }
    private void UpdateUserFromRequest(User user, UserRequest userRequest) {
   user.setFirstname(userRequest.getFirstname());
   user.setLastname(userRequest.getLastname());
   user.setEmail(userRequest.getEmail());
   user.setPhone(userRequest.getPhone());
   if(userRequest.getAddress()!=null){
       Address address = new Address();
       address.setStreet(userRequest.getAddress().getStreet());
       address.setCity(userRequest.getAddress().getCity());
       address.setState(userRequest.getAddress().getState());
       address.setCountry(userRequest.getAddress().getCountry());
       address.setZipcode(userRequest.getAddress().getZipcode());
       user.setAddress(address);
   }
    }
    private UserResponse mapToUserResponse(User user){
        UserResponse response = new UserResponse();
        response.setId(String.valueOf(user.getId()));
        response.setFirstname(user.getFirstname());
        response.setLastname(user.getLastname());
        response.setEmail(user.getEmail());
        response.setPhone(user.getPhone());
        response.setRole(user.getRole());
     if(user.getAddress()!=null){
         AddressDto addressDto = new AddressDto();
         addressDto.setStreet(user.getAddress().getStreet());
         addressDto.setCity(user.getAddress().getCity());
         addressDto.setState(user.getAddress().getState());
         addressDto.setCountry(user.getAddress().getCountry());
         addressDto.setZipcode(user.getAddress().getZipcode());
         response.setAddress(addressDto);
     }
     return response;
    }
}
