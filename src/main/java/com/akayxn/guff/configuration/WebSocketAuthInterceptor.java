package com.akayxn.guff.configuration;

import com.akayxn.guff.model.User;
import com.akayxn.guff.service.JwtService;
import com.akayxn.guff.service.UserDetailsServiceImpl;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.Message;
import org.springframework.messaging.MessageChannel;
import org.springframework.messaging.simp.stomp.StompCommand;
import org.springframework.messaging.simp.stomp.StompHeaderAccessor;
import org.springframework.messaging.support.ChannelInterceptor;
import org.springframework.messaging.support.MessageHeaderAccessor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;

@Configuration
@RequiredArgsConstructor
public class WebSocketAuthInterceptor implements ChannelInterceptor {

    private final JwtService jwtService;
    private final UserDetailsServiceImpl userDetailsService;


    @Override
    public Message<?> preSend(Message<?> message, MessageChannel channel) {
        StompHeaderAccessor accessor = MessageHeaderAccessor.getAccessor(
                message, StompHeaderAccessor.class
        );
        if(accessor !=null && StompCommand.CONNECT.equals(accessor.getCommand())){
            var token = accessor.getFirstNativeHeader("Authorization");


            if(token!=null && token.startsWith("Bearer ")){
                token = token.substring(7);

                String email = jwtService.getEmailFromToken(token);

                var loadedUser = userDetailsService.loadUserByUsername(email);

                var isValid = jwtService.isValidToken((User)loadedUser,token);
                if(isValid){
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(loadedUser,null,loadedUser.getAuthorities());

                    SecurityContextHolder.getContext().setAuthentication(authToken);

                }
            }


        }

        return message;
    }
}
