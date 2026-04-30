package com.leadsguru.chatbot.service;

import com.leadsguru.chatbot.dto.*;

public interface AuthService {
    AuthResponseDto login(LoginRequestDto request);
    AuthResponseDto register(RegisterRequestDto request);
    UserDto getCurrentUser(String email);
}
