package tn.esprit.spring.control;

import java.util.List;
import org.springframework.web.bind.annotation.*;

import tn.esprit.spring.dto.UserDto;
import tn.esprit.spring.entities.User;
import tn.esprit.spring.services.IUserService;

@RestController
@RequestMapping("/user")
public class UserRestControl {

    private final IUserService userService;

    public UserRestControl(IUserService userService) {
        this.userService = userService;
    }

    @GetMapping("/retrieve-all-users")
    public List<User> retrieveAllUsers() {
        return userService.retrieveAllUsers();
    }

    @GetMapping("/retrieve-user/{user-id}")
    public User retrieveUser(@PathVariable("user-id") String userId) {
        return userService.retrieveUser(userId);
    }

    @PostMapping("/add-user")
    public User addUser(@RequestBody UserDto dto) {
        return userService.addUser(toEntity(dto));
    }

    @DeleteMapping("/remove-user/{user-id}")
    public void removeUser(@PathVariable("user-id") String userId) {
        userService.deleteUser(userId);
    }

    @PutMapping("/modify-user")
    public User updateUser(@RequestBody UserDto dto) {
        User user = toEntity(dto);
        user.setId(dto.getId());
        return userService.updateUser(user);
    }

    private User toEntity(UserDto dto) {
        return new User(dto.getFirstName(), dto.getLastName(), dto.getDateNaissance(), dto.getRole());
    }
}
