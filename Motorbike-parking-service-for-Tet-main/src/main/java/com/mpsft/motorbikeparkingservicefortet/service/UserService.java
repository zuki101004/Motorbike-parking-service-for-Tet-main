package com.mpsft.motorbikeparkingservicefortet.service;

import com.mpsft.motorbikeparkingservicefortet.dto.request.RegisterRequest;
import com.mpsft.motorbikeparkingservicefortet.entity.User;
import java.util.List;
import java.util.Optional;

public interface UserService {
    List<User> findAll();
    Optional<User> findById(Integer id);
    User save(User user);
    void deleteById(Integer id);

    void sendOtp(String email);

    boolean verifyOtp(String email, String otp);

    void register(RegisterRequest request);

    User login(String email, String password);


}
