package com.project.Blog.Security;

import com.project.Blog.Models.User;
import com.project.Blog.Repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;


@AllArgsConstructor
@NoArgsConstructor
public class BlogUserDetailsService implements UserDetailsService {

    private UserRepository userRepository;

    @Override //here it throw bad credential exception we handling it in error controller
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found"+email));

        return new BlogUserDetails(user);
    }
}
