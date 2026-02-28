package com.ecommerce.project.payload;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//Generic response wrapper for API operations.
@Data
@NoArgsConstructor
@AllArgsConstructor
public class APIResponse {
    public String message;
    public boolean status;
}
