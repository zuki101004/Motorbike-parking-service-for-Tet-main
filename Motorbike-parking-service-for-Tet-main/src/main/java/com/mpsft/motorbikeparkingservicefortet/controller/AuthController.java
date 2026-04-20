package com.mpsft.motorbikeparkingservicefortet.controller;

import com.mpsft.motorbikeparkingservicefortet.dto.request.LoginRequest;
import com.mpsft.motorbikeparkingservicefortet.dto.request.OtpRequest;
import com.mpsft.motorbikeparkingservicefortet.dto.request.RegisterRequest;
import com.mpsft.motorbikeparkingservicefortet.dto.request.VerifyOtpRequest;
import com.mpsft.motorbikeparkingservicefortet.entity.User;
import com.mpsft.motorbikeparkingservicefortet.service.UserService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService userService;

    @PostMapping("/login")
    public String loginForm(LoginRequest req, HttpSession session) {

        User user = userService.login(req.getEmail(), req.getPassword());

        if (user != null) {
            session.setAttribute("user", user);
            return "redirect:/home";
        }

        return "redirect:/login";
    }

    @PostMapping("/register")
    public String registerForm(RegisterRequest req) {

        userService.register(req);

        return "redirect:/login";
    }

    @PostMapping("/send-otp")
    public String sendOtpForm(RegisterRequest req, HttpSession session) {

        // tạo object user tạm (hoặc dùng RegisterRequest)
        req.setEmail(req.getEmail());

        session.setAttribute("registerUser", req);

        userService.sendOtp(req.getEmail());

        return "redirect:/otp-page";
    }

    @PostMapping("/verify-otp")
    public String verifyForm(VerifyOtpRequest req,
                             HttpSession session,
                             RedirectAttributes redirectAttributes) {

        RegisterRequest registerUser =
                (RegisterRequest) session.getAttribute("registerUser");

        boolean ok = userService.verifyOtp(registerUser.getEmail(), req.getOtp());

        if (ok) {
            userService.register(registerUser);
            session.removeAttribute("registerUser");
            redirectAttributes.addFlashAttribute("success", "Đăng ký thành công!");

            return "redirect:/login";
        }

        return "redirect:/otp-page";
    }

    @PostMapping("/resend-otp")
    public String resendOtp(HttpSession session) {

        RegisterRequest user =
                (RegisterRequest) session.getAttribute("registerUser");

        if (user != null) {
            userService.sendOtp(user.getEmail());
        }

        return "redirect:/otp-page";
    }
}


