package com.thana.securitysample.Config;

import com.thana.securitysample.Service.MyUserDetailsService;
import net.minidev.json.JSONUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserRequest;
import org.springframework.security.oauth2.client.oidc.userinfo.OidcUserService;
import org.springframework.security.oauth2.client.userinfo.DefaultOAuth2UserService;
import org.springframework.security.oauth2.client.userinfo.OAuth2UserRequest;
import org.springframework.security.oauth2.core.OAuth2AuthenticationException;
import org.springframework.security.oauth2.core.OAuth2Error;
import org.springframework.security.oauth2.core.oidc.user.OidcUser;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Service;

@Service
public class CustomOauth2Login extends OidcUserService {
    @Autowired
    private MyUserDetailsService myUserDetailsService;

    @Override
    public OidcUser loadUser(OidcUserRequest userRequest) throws OAuth2AuthenticationException {
        System.out.println("Entered load user service");
        OidcUser oAuth2User = super.loadUser(userRequest);
        String email = oAuth2User.getEmail();
        System.out.println(email);
        try {
            UserDetails ud = myUserDetailsService.loadUserByUsername(email);
        }
         catch(Exception e) {
             System.out.println("Entered catch exception");
            throw new OAuth2AuthenticationException(new OAuth2Error("User does not exist"));}
        return oAuth2User;
    }
}
