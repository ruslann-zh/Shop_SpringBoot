package IT1_2211.springProject.service;

import org.springframework.security.core.userdetails.UserDetailsService;

public interface UserService extends UserDetailsService {
    Boolean updateUser(String username, String oldPassword, String newPassword, String rePassword);
}