package com.texezer.PeopleFlow.Services;

import com.texezer.PeopleFlow.Entity.Users;
import com.texezer.PeopleFlow.HelperClass.CustomUserDetails;
import com.texezer.PeopleFlow.Repo.UsersRepo;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomUserDetailService implements UserDetailsService {

    private final UsersRepo usersRepo;

    public CustomUserDetailService(UsersRepo usersRepo) {
        this.usersRepo = usersRepo;
    }

    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {

        Users user = usersRepo.findByUserName(username)
                .orElseThrow(() ->
                        new UsernameNotFoundException("User not found"));

        return new CustomUserDetails(
                user.getUserName(),
                user.getPassword(),
                user.getRole()
        );
    }
}
