package com.thanhhn.bookingsystem.service;

import com.thanhhn.bookingsystem.dto.*;
import com.thanhhn.bookingsystem.security.CustomUserDetails;

public interface AuthService {
    void signUp(RegisterRequest registerRequest);

    AuthResponse signIn(LoginRequest loginRequest);

    void forgotPassword(ForgotRequest forgotRequest);

    void changePassword(CustomUserDetails userDetails, ChangePasswordRequest changePasswordRequest);

    UserResponse getProfile(CustomUserDetails userDetails);
}
