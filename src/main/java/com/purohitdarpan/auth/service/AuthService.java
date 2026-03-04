package com.purohitdarpan.auth.service;

import com.purohitdarpan.auth.dto.AuthResponse;
import com.purohitdarpan.auth.dto.LoginRequest;
import com.purohitdarpan.auth.dto.RegisterRequest;

public interface AuthService {
    AuthResponse register(RegisterRequest request);
    AuthResponse login(LoginRequest request);
}
