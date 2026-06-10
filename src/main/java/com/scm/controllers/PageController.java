package com.scm.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.scm.entities.User;
import com.scm.forms.UserForm;
import com.scm.halpers.Message;
import com.scm.halpers.MessageType;

import jakarta.servlet.http.HttpSession;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Controller
@Slf4j
@RequiredArgsConstructor
public class PageController {
    @GetMapping("/home")
    public String home(Model model) {
        log.info("Home Page handler");
        model.addAttribute("activePage", "home");
        return "home";
    }

    @GetMapping("/")
    public String index() {
        return "redirect:/home";
    }

    @RequestMapping("/about")
    public String aboutPage(Model model) {
        log.info("About Page handler");
        model.addAttribute("activePage", "about");
        return "about";
    }

    @RequestMapping("/services")
    public String servicesPage(Model model) {
        log.info("Services Page handler");
        model.addAttribute("activePage", "services");
        return "services";
    }

    // Login
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("activePage", "contact");
        return "contact";
    }

    // Registration Page
    @GetMapping("/register")
    public String register(Model model) {
        UserForm userForm = new UserForm();
        // Setting Default Data if User reach to the Register Form

        // Here model is used to get the data from register.html Form Tag<>
        model.addAttribute("userForm", userForm);
        return "register";
    }

    // Ragistration Proccess
    // Handler for form register Requesting
    @PostMapping(value = "/do-register")
    public String processResgister(@Valid @ModelAttribute UserForm userForm, BindingResult result,
            HttpSession session) {
        log.info("Processing Registration");
        log.info("{}", userForm);
        if (result.hasErrors()) {
            return "register";
        }

        User user = new User();
        user.setName(userForm.getName());
        user.setEmail(userForm.getEmail());
        user.setPassword(userForm.getPassword());
        user.setAbout(userForm.getAbout());
        user.setPhoneNumber(userForm.getPhoneNumber());
        user.setProfilePic(
                "https://instagram.fdel1-2.fna.fbcdn.net/v/t51.2885-19/418604310_780339490601707_6368887317037292170_n.jpg?_nc_ht=instagram.fdel1-2.fna.fbcdn.net&_nc_cat=107&_nc_ohc=nbAVXytlDNYQ7kNvgGNixe5&_nc_gid=d9983fda04854119b4df7053790952c9&edm=ALGbJPMBAAAA&ccb=7-5&oh=00_AYAuqRhpSAZrKBVF9Ovj0mYgtIqE22BqtMRzUBSK4-5neg&oe=679E4E2B&_nc_sid=7d3ac5");

        Message message = Message.builder().content("Registration Successful").type(MessageType.green).build();
        session.setAttribute("message", message);
        return "redirect:/register";
    }
}
