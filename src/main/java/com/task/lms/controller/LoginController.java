package com.task.lms.controller;

import com.task.lms.model.dto.EmailAndPasswordDTO;
import com.task.lms.model.dto.PasswordChangeDTO;
import com.task.lms.model.dto.RefreshTokenRequestDTO;
import com.task.lms.model.entity.Users;
import com.task.lms.repository.IUserRepository;
import com.task.lms.security.SecurityConstants;
import com.task.lms.security.jwt.JWTToken;
import com.task.lms.security.jwt.JWTUtil;
import com.task.lms.model.dto.JwtResponseDTO;
import com.task.lms.service.impl.CustomUserDetailsService;
import com.task.lms.service.impl.LoginService;
import com.task.lms.service.impl.UserService;
import com.task.lms.utils.GeneralUtils;
import com.task.lms.utils.Notification;
import com.task.lms.utils.enums.NotificationMessage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;


import static com.task.lms.security.SecurityConstants.AUTHORIZATION_HEADER;
import static com.task.lms.utils.enums.NotificationMessage.*;

@RestController
@RequestMapping(value = "/api/v1/auth")
@CrossOrigin
@Tag(name = "Login", description = "Kullanıcı Giriş & Şifre İşlemleri")
public class LoginController {

    private final AuthenticationManager authenticationManager;
    private final JWTUtil jwtUtil;
    private final LoginService loginService;
    private final CustomUserDetailsService customUserDetailsService;
    private final JWTUtil JWTUtil;
    private final IUserRepository  userRepository;
    private final UserService userService;

    public LoginController(AuthenticationManager authenticationManager, JWTUtil jwtUtil, LoginService loginService, CustomUserDetailsService customUserDetailsService, JWTUtil jwtUtil1, IUserRepository userRepository, UserService userService) {
        this.authenticationManager = authenticationManager;
        this.jwtUtil = jwtUtil;
        this.loginService = loginService;
        this.customUserDetailsService = customUserDetailsService;
        JWTUtil = jwtUtil1;
        this.userRepository = userRepository;
        this.userService = userService;
    }

/*    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody EmailAndPasswordDTO req) {
        Authentication auth = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(req.getEmail(), req.getPassword()));
        UserDetails userDetails = userDetailsService.loadUserByUsername(req.getEmail());
        String token = jwtUtil.generateToken(userDetails);
        return ResponseEntity.ok(token);
    }*/

    //@RequestMapping(method = RequestMethod.POST)
    @PostMapping("/login")
    @Operation(summary = "Giriş Yap")
    public ResponseEntity login(@RequestBody EmailAndPasswordDTO emailAndPasswordDTO) {

        Users user = loginService.checkEmailAndPassword(emailAndPasswordDTO.getEmail(), emailAndPasswordDTO.getPassword());
        if (user == null) {
            return new ResponseEntity(new Notification(NotificationMessage.FAILED_TO_SIGN_IN), HttpStatus.UNAUTHORIZED);
        }
        String jwt = authorize(emailAndPasswordDTO);
        HttpHeaders httpHeaders = new HttpHeaders();
        SecurityConstants.JWT_TOKENS.put(jwt,"1");
        httpHeaders.add(AUTHORIZATION_HEADER, jwt);
       return new ResponseEntity<>(new JWTToken(jwt,user), httpHeaders, HttpStatus.OK);
      /// return ResponseEntity.ok("sfdeferfre");

    }

    @PostMapping("/refresh-token")
    @Operation(summary = "Refresh Token")
    public ResponseEntity<?> refreshToken(@RequestBody RefreshTokenRequestDTO request) {
        String refreshToken = request.getRefreshToken();

        // Refresh token geçerli mi?
        if (!JWTUtil.isTokenValid(refreshToken)) {
            return new ResponseEntity(new Notification(NotificationMessage.INVALID_REFRESH_TOKEN), HttpStatus.UNAUTHORIZED);
        }
        String email = JWTUtil.extractUsername(refreshToken);
        Users user = userRepository.findByEmail(email);
        UserDetails userDetails = customUserDetailsService.loadUserByUsername(user.getEmail());
        String newAccessToken = jwtUtil.generateToken(userDetails);
        return ResponseEntity.ok(new JwtResponseDTO(newAccessToken, refreshToken));
    }


    @RequestMapping(value = "/forgot-password", method = RequestMethod.POST)
    @Operation(summary = "Şifre Değiştir")
    public ResponseEntity changePassword(@RequestBody PasswordChangeDTO passwordChangeDto) {
        userService.changePassword(passwordChangeDto);
        return new ResponseEntity(new Notification(PASSWORD_CHANGED_SUCCESSFULLY), HttpStatus.OK);
    }

    public String authorize(EmailAndPasswordDTO emailAndPasswordDTO) {
        UsernamePasswordAuthenticationToken authenticationToken =
                new UsernamePasswordAuthenticationToken(emailAndPasswordDTO.getEmail(), emailAndPasswordDTO.getPassword());

        Authentication authentication = this.authenticationManager.authenticate(authenticationToken);
        SecurityContextHolder.getContext().setAuthentication(authentication);
        UserDetails userDetails = customUserDetailsService.loadUserByUsername(emailAndPasswordDTO.getEmail());
        return jwtUtil.generateToken(userDetails);
    }



}
