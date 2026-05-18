package com.akayxn.guff.service;

import com.akayxn.guff.dto.AuthResponse;
import com.akayxn.guff.dto.SignInRequestDto;
import com.akayxn.guff.dto.SignUpRequestDto;
import com.akayxn.guff.exception.ResourceAlreadyExistsException;
import com.akayxn.guff.exception.ResourceNotFoundException;
import com.akayxn.guff.model.User;
import com.akayxn.guff.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    private final PasswordEncoder passwordEncoder;

    public AuthResponse register(SignUpRequestDto request){

        if(userRepository.existsByEmailAndUsername(request.getEmail(),request.getUsername()))
            throw new ResourceAlreadyExistsException("Username or Email Already Exists!");


        User user = new User();
        user.setEmail(request.getEmail());
        user.setUsername(request.getUsername());
        user.setPassword(passwordEncoder.encode(request.getPassword()));
        user.setProfilePicture("string");
//        have to change the profile picture variable later on when implementing Cloudinary
       var savedUser = userRepository.save(user);

       var token= jwtService.generateToken(savedUser);
        return new AuthResponse(token);

    }

    public AuthResponse login(SignInRequestDto request){
        var auth =authenticationManager.authenticate
                (new UsernamePasswordAuthenticationToken(request.getEmail(),request.getPassword()));


        var searchedUser = (User)auth.getPrincipal();

        var token= jwtService.generateToken(searchedUser);
        return new AuthResponse(token);

//        so basically this method works like this firstly we have the authentication manager which
//        internally loads the user by email and also checks the password using the PasswordEncoder
//        and if there isn't a user like that then it would throw an exception else it would return
//        an authenticated value then by using that value we can just load the user , the user is
//         inside the principal so basically we get that and we typecast it into an actual user object
//        then by using that we generated token and returned it

    }
}
