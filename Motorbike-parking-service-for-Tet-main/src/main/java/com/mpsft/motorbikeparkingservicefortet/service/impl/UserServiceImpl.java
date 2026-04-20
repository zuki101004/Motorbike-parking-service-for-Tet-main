package com.mpsft.motorbikeparkingservicefortet.service.impl;

import com.mpsft.motorbikeparkingservicefortet.dto.request.RegisterRequest;
import com.mpsft.motorbikeparkingservicefortet.entity.User;
import com.mpsft.motorbikeparkingservicefortet.repository.UserRepository;
import com.mpsft.motorbikeparkingservicefortet.service.UserService;
import com.mpsft.motorbikeparkingservicefortet.util.EmailService;
import com.mpsft.motorbikeparkingservicefortet.util.OtpStore;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;
import java.util.Random;

@Service
public class UserServiceImpl implements UserService {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private OtpStore otpStore;

    @Autowired
    private EmailService emailService;
    @Override
    public List<User> findAll() {
        return userRepository.findAll();
    }

    @Override
    public Optional<User> findById(Integer id) {
        return userRepository.findById(id);
    }

    @Override
    public User save(User user) {
        return userRepository.save(user);
    }

    @Override
    public void deleteById(Integer id) {
        userRepository.deleteById(id);
    }

    @Override
    public void sendOtp(String email) {
        String otp = generateOtp();
        otpStore.saveOtp(email, otp);
        emailService.sendOtp(email, otp);
    }
    @Override
    public boolean verifyOtp(String email, String otp) {

        String stored = otpStore.getOtp(email);

        if (stored != null && stored.equals(otp)) {
            otpStore.removeOtp(email);
            return true;
        }

        return false;
    }    @Override
    public void register(RegisterRequest req) {

        User user = new User();

        user.setFullName(req.getFullName());
        user.setEmail(req.getEmail());
        user.setPhoneNumber(req.getPhoneNumber());
        user.setPasswordHash(passwordEncoder.encode(req.getPassword()));
        user.setRole("USER");

        userRepository.save(user);
    }

    @Override
    public User login(String email, String password) {

        User user = userRepository.findByEmail(email).orElse(null);

        if (user != null && passwordEncoder.matches(password, user.getPasswordHash())) {
            return user;
        }

        return null;
    }


    private String generateOtp() {
        return String.valueOf(new Random().nextInt(900000) + 100000);
    }

}
