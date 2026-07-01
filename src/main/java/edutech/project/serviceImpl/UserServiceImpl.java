package edutech.project.serviceImpl;

import edutech.project.dto.request.UserRequestDTO;
import edutech.project.dto.response.UserResponseDTO;
import edutech.project.exception.DuplicateResourceException;
import edutech.project.exception.ResourceNotFoundException;
import edutech.project.model.User;
import edutech.project.repository.UserRepo;
import edutech.project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepo userRepo;
    @Override
    public  UserResponseDTO createUser(UserRequestDTO request){
        // check user exists
        if (userRepo.existsByUsername(request.getUsername())) {
            throw new DuplicateResourceException("Username already exists");
        }
        if(userRepo.existsByEmail(request.getEmail())){
            throw new DuplicateResourceException("Email already exists");
        }
        User user =new User();
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        // save
        User savedUser=userRepo.save(user);
        return maptoResponse(savedUser);
    }
    @Override
    public UserResponseDTO getUserById(Long userId){
        User user =userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User Not Found"));
        return maptoResponse(user);
    }
    @Override
    public List<UserResponseDTO> getAllUser(){
        List<User> users= userRepo.findAll();
        List<UserResponseDTO> response=new ArrayList<>();
        for(User user: users){
            response.add(maptoResponse(user));
        }
        return response;
    }
    @Override
    public UserResponseDTO updateUser(Long userId,UserRequestDTO request){
        User user = userRepo.findById(userId).orElseThrow(()-> new ResourceNotFoundException("User doesn't exists"));
        // Check duplicate username
        if (userRepo.existsByUsernameAndUserIdNot(request.getUsername(), userId)) {
            throw new DuplicateResourceException("Username already exists");
        }
        // Check duplicate email
        if (userRepo.existsByEmailAndUserIdNot(request.getEmail(), userId)) {
            throw new DuplicateResourceException("Email already exists");
        }
        user.setUsername(request.getUsername());
        user.setPassword(request.getPassword());
        user.setEmail(request.getEmail());
        user.setRole(request.getRole());
        User updatedUser = userRepo.save(user);
        return maptoResponse(updatedUser);
    }

    @Override
    public void deleteUser(Long userId) {
        User user = userRepo.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));
        userRepo.delete(user);
    }

    private UserResponseDTO maptoResponse(User user){
        return UserResponseDTO.builder()
                .userId(user.getUserId())
                .username(user.getUsername())
                .email(user.getEmail())
                .role(user.getRole())
                .enabled(user.getEnabled())
                .accountLocked(user.getAccountLocked())
                .build();

    }

}
