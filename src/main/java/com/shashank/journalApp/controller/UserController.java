package com.shashank.journalApp.controller;

        import com.shashank.journalApp.ApiResponse.WeatherResponse;
        import com.shashank.journalApp.entity.User;
        import com.shashank.journalApp.journalRepositary.UserRepository;
        import com.shashank.journalApp.service.UserService;
        import com.shashank.journalApp.service.WeatherService;
        import org.springframework.beans.factory.annotation.Autowired;
        import org.springframework.http.HttpStatus;
        import org.springframework.http.ResponseEntity;
        import org.springframework.security.core.Authentication;
        import org.springframework.security.core.context.SecurityContextHolder;
        import org.springframework.web.bind.annotation.*;

        import java.util.List;
        import java.util.Optional;

@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    private UserService userService;
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WeatherService weatherService;

    @GetMapping
    public List<User> getAllUsers(){
        return userService.getAll();
    }

    @PostMapping
    public void createEntry(@RequestBody User user){
        userService.saveNewUser(user);
    }

    @PutMapping
    public ResponseEntity<?> updateUser(@RequestBody User user){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        String username=authentication.getName();

        User userInDb=userService.findByUserName(username);
        if(userInDb==null){
            return new ResponseEntity<>("User Not Found",HttpStatus.NO_CONTENT);
        }
        userInDb.setUserName(user.getUserName());
        userInDb.setPassword(user.getPassword());
        userService.saveNewUser(userInDb);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @DeleteMapping
    public ResponseEntity<?> deleteUserById(){
        Authentication authentication= SecurityContextHolder.getContext().getAuthentication();
        userRepository.deleteByUserName(authentication.getName());
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/weatherGreet")
    public ResponseEntity<?> greeting(){
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        String userName=authentication.getName();
        WeatherResponse response= weatherService.getWeather("Mumbai");
        String greet="";
        if(response!=null)greet="Hello "+userName+" Weather feels like "+ response.getMain().getTemp();
        return new ResponseEntity<>(greet,HttpStatus.OK);
    }
}
