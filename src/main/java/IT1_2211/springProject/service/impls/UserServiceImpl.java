package IT1_2211.springProject.service.impls;

import IT1_2211.springProject.entity.Users;
import IT1_2211.springProject.repository.UserRepo;
import IT1_2211.springProject.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    UserRepo userRepo;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Users user = userRepo.findByUsername(username);
        if (user != null) {
            return new org.springframework.security.core.userdetails.User(
                    user.getUsername(),
                    user.getPassword(),
                    Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + user.getRole()))
            );
        }

        throw new UsernameNotFoundException("User not found");

//        Users user = userRepo.findByEmail(username);  // Используем UserRepository для поиска по имени
//        if (user == null) {
//            throw new UsernameNotFoundException("User not found with username: " + username);
//        }
//        return org.springframework.security.core.userdetails.User
//                .withUsername(user.getUsername())
//                .password(user.getPassword())
//                .roles(String.valueOf(user.getPermissions()))
//                .build();
    }

    @Override
    public Boolean updateUser(String username, String oldPassword, String newPassword, String rePassword) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        Users currentUser = (Users) auth.getPrincipal();

        if (currentUser != null && passwordEncoder.matches(currentUser.getPassword(), oldPassword)) {
            if (!oldPassword.equals(newPassword) && newPassword.equals(rePassword)) {
                currentUser.setUsername(username);
                currentUser.setPassword(passwordEncoder.encode(newPassword));
                userRepo.save(currentUser);
                return true;
            }
        }
        return null;
    }
}