package com.leadsguru.chatbot.dto;

import com.leadsguru.chatbot.entity.User;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserDto {

    private Long id;
    private String email;
    private String fullName;
    private String phone;
    private String company;
    private User.Role role;
    private String avatarUrl;

    public static UserDto fromEntity(User user) {
        return UserDto.builder()
                .id(user.getId())
                .email(user.getEmail())
                .fullName(user.getFullName())
                .phone(user.getPhone())
                .company(user.getCompany())
                .role(user.getRole())
                .avatarUrl(user.getAvatarUrl())
                .build();
    }
}
