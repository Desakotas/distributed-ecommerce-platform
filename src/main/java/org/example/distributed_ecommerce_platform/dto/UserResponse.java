package org.example.distributed_ecommerce_platform.dto;

import lombok.Data;
import org.example.distributed_ecommerce_platform.models.UserRole;

@Data
public class UserResponse  {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role;
    private AddressDTO address;
}
