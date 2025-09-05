package com.ujwal.Ujwal.Pos.System.Controller;

import com.ujwal.Ujwal.Pos.System.Entity.User;
import com.ujwal.Ujwal.Pos.System.Interface.UserService;
import com.ujwal.Ujwal.Pos.System.PayLoad.UserDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;
import java.time.LocalDateTime;
@RestController
public class UserController {
    @Autowired
    private  UserService userService;
    @GetMapping("/profile")
    public ResponseEntity<UserDto> getUserProfile(@RequestHeader("Authorization") String jwt){
        User user = userService.getUserFromJwtToken(jwt);
        UserDto userDto = convertoDto(user);
        return ResponseEntity.ok(userDto);
    }
    private UserDto convertoDto(User user){
        UserDto userDto = new UserDto();
        userDto.setEmail(user.getEmail());
        userDto.setId(user.getId());
        userDto.setFullName(user.getFullName());
        userDto.setUserRole(user.getUserRole());
        userDto.setLastLogin(LocalDateTime.now());
        return userDto;
    }
    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getUserById(@PathVariable Long id,@RequestHeader("Authorization") String jwt){
        User user = userService.getUserById(id);
        return ResponseEntity.ok(convertoDto(user));
    }

}
