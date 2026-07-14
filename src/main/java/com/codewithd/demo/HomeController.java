package com.codewithd.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;


@RestController
public class HomeController {

    private final AppUserRepository userRepository;

    public HomeController(AppUserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    public List<AppUser> users() {
        return userRepository.findAll();
    }

    @PostMapping("/users")
    public AppUser addUser(@RequestBody AppUser user) {
        return userRepository.save(user);
    }

    @RequestMapping("/hi")
    public HashMap<String,String> index() {
        HashMap<String,String> map = new HashMap<>();
        map.put("message","Hello");
        return map;
    }

    @RequestMapping("/aka")
    public String hi(){
        return "Akash";
    }

    @PostMapping("/login")
    public Map<String,String> login(@RequestBody User user) {
        Map<String,String> map = new HashMap<>();
        if(user.getName().equals("dhanush")){
            map.put("Message","Successfully logged in!!");
        }else {
            map.put("Message","Not allowed");
        }
        return map;
    }
}