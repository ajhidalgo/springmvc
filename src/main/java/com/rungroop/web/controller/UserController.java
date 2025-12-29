package com.rungroop.web.controller;

import com.rungroop.web.model.UserEntity;
import com.rungroop.web.security.SecurityUtil;
import com.rungroop.web.service.ClubService;
import com.rungroop.web.service.EventService;
import com.rungroop.web.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.ui.Model;

@Controller
public class UserController {
    private ClubService clubService;
    private EventService eventService;
    private UserService userService;

    public UserController (ClubService clubService, EventService eventService, UserService userService) {
        this.clubService = clubService;
        this.eventService = eventService;
        this.userService = userService;
    }

    @GetMapping("/user/profile")
    public String userHome(Model model) {
        String username = SecurityUtil.getSessionUser();
        if (username != null){
            UserEntity user = userService.findByUsername(username);
            model.addAttribute("user", user);
            model.addAttribute("clubs", user.getClubs());
        }
        return "user-profile";
    }
}
