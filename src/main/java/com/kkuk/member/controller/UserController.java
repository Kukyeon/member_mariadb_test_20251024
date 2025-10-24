package com.kkuk.member.controller;

import com.kkuk.member.entity.User;
import com.kkuk.member.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@Controller
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public String getAllUsers(Model model){
        model.addAttribute( "userList" , userRepository.findAll());
        return "user-list";
    }

    @GetMapping("/new")
    public String createUserForm(Model model){

        model.addAttribute("user", new User());

        return "user-form";
    }

    @PostMapping
    public String createUser(User user) {
        userRepository.save(user);
        return "redirect:/users";
    }
}
