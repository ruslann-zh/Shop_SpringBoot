package IT1_2211.springProject.controller;

import IT1_2211.springProject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping(value = "/login")
    @PreAuthorize("isAnonymous()")
    public String getLogin() {
        return "login";
    }

    @GetMapping(value = "/profile")
    @PreAuthorize("isAuthenticated()")
    public String getProfile() {
        return "profile";
    }

    @PostMapping(value = "/update")
    @PreAuthorize("isAuthenticated()")
    public String updateUser(@RequestParam(name = "username") String username,
                             @RequestParam(name = "oldPassword") String oldPassword,
                             @RequestParam(name = "newPassword") String newPassword,
                             @RequestParam(name = "rePassword") String rePassword) {
        Boolean update = userService.updateUser(username, oldPassword, newPassword, rePassword);

        String redirect = "redirect:/profile?newRepPassword";
        if (update == null) {
            redirect = "redirect:/profile?OldAndNew";
        } else if (update) {
            redirect = "redirect:/profile";
        }
        return redirect;
    }
}