package edutech.project.controller;

import edutech.project.dto.request.UserRequestDTO;
import edutech.project.dto.response.UserResponseDTO;
import edutech.project.model.User;
import edutech.project.service.UserService;
import jakarta.validation.Valid;
import jakarta.persistence.PostUpdate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
public class UserController {
    @Autowired
    private UserService userService;

    @PostMapping
    public ResponseEntity<UserResponseDTO> createUser(@Valid @RequestBody UserRequestDTO request){
        UserResponseDTO response = userService.createUser(request);
        return new  ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @GetMapping
    public List<UserResponseDTO> getAllCourses(){
        return userService.getAllUser();
    }

    @GetMapping("/{userId}")
    public ResponseEntity<UserResponseDTO> getUserById(@PathVariable Long userId){
        return ResponseEntity.ok(userService.getUserById(userId));
    }
    @PutMapping("/{userId}")
    public ResponseEntity<String> updateUser(@PathVariable Long userId,@RequestBody UserRequestDTO request){
        userService.updateUser(userId,request);
        return ResponseEntity.ok("User updated successfully");
    }
    @DeleteMapping("/{userId}")
        public ResponseEntity<String> deleteUser(@PathVariable Long userId){
            userService.deleteUser(userId);
            return ResponseEntity.ok("User deleted successfully");
        }
    }
