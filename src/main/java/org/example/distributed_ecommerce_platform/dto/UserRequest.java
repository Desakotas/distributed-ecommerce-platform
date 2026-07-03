package org.example.distributed_ecommerce_platform.dto;

import lombok.Data;
import org.example.distributed_ecommerce_platform.models.UserRole;

@Data
public class UserRequest {
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private AddressDTO address;
}
