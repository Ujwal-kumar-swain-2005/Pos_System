package com.ujwal.Ujwal.Pos.System.Interface;

import com.ujwal.Ujwal.Pos.System.Entity.User;

public interface UserService {
     User getUserFromJwtToken(String token);
     User getCurrentUser(String jwt);
    User getUserByEmail(String email);
     User getUserById(Long id);
}
