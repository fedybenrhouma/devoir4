package com.fadi.users.users.service;


import com.fadi.users.users.entity.Role;
import com.fadi.users.users.entity.User;
import com.fadi.users.users.entity.VerificationToken;
import com.fadi.users.users.exception.EmailAlreadyExistsException;
import com.fadi.users.users.exception.ExpiredTokenException;
import com.fadi.users.users.exception.InvalidTokenException;
import com.fadi.users.users.register.RegistationRequest;
import com.fadi.users.users.repository.VerificationTokenRepository;
import com.fadi.users.users.repos.RoleRepository;
import com.fadi.users.users.repos.UserRepository;
import com.fadi.users.users.util.EmailSender;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Optional;
import java.util.Random;


@Transactional
@Service
public class UserServiceImpl implements UserService {

  @Autowired
  private UserRepository userRep;

  @Autowired
  private RoleRepository roleRep;

  @Autowired
  private BCryptPasswordEncoder bCryptPasswordEncoder;
  
  @Autowired
  private VerificationTokenRepository verificationTokenRepo;
  
  @Autowired
  private EmailSender emailSender;

  @Override
  public User saveUser(User user) {
    user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
    return userRep.save(user);
  }

  @Override
  public User addRoleToUser(String username, String rolename) {
    User usr = userRep.findByUsername(username);
    Role r = roleRep.findByRole(rolename);
    usr.getRoles().add(r);
    return userRep.save(usr);
  }

  @Override
  public Role addRole(Role role) {
    return roleRep.save(role);
  }

  @Override
  public User findUserByUsername(String username) {
    return userRep.findByUsername(username);
  }
  @Override
  public List<User> findAllUsers() {
    return userRep.findAll();
  }
  
  @Override
  public User registerUser(RegistationRequest request) {
    Optional<User> optionaluser = userRep.findByEmail(request.getEmail());
    if(optionaluser.isPresent())
      throw new EmailAlreadyExistsException("email déjà existant!");
    
    User newUser = new User();
    newUser.setUsername(request.getUsername());
    newUser.setEmail(request.getEmail());
    newUser.setPassword(bCryptPasswordEncoder.encode(request.getPassword()));
    newUser.setEnabled(false);
    userRep.save(newUser);
    
    //ajouter à newUser le role par défaut USER
    try {
      Role r = roleRep.findByRole("USER");
      if (r != null) {
        List<Role> roles = new ArrayList<>();
        roles.add(r);
        newUser.setRoles(roles);
        userRep.save(newUser);
      }
    } catch (Exception e) {
      // If multiple USER roles exist, get the first one
      System.err.println("Warning: Issue with Role query: " + e.getMessage());
      List<Role> allRoles = roleRep.findAll();
      Role userRole = allRoles.stream()
        .filter(role -> "USER".equals(role.getRole()))
        .findFirst()
        .orElse(null);
      if (userRole != null) {
        List<Role> roles = new ArrayList<>();
        roles.add(userRole);
        newUser.setRoles(roles);
        userRep.save(newUser);
      }
    }
    
    //génère le code secret
    String code = this.generateCode();
    
    VerificationToken token = new VerificationToken(code, newUser);
    verificationTokenRepo.save(token);
    
    //envoyer par email pour valider l'email de l'utilisateur
    try {
      sendEmailUser(newUser, token.getToken());
    } catch (Exception e) {
      // Log the error but don't fail registration
      System.err.println("Failed to send verification email: " + e.getMessage());
    }
    
    return newUser;
  }
  
  public String generateCode() {
    Random random = new Random();
    Integer code = 100000 + random.nextInt(900000);
    return code.toString();
  }
  
  public void sendEmailUser(User u, String code) {
    String emailBody = "Bonjour " + "<h1>" + u.getUsername() + "</h1>" +
                       " Votre code de validation est " + "<h1>" + code + "</h1>";
    emailSender.sendEmail(u.getEmail(), emailBody);
  }
  
  @Override
  public User validateToken(String code) {
    VerificationToken token = verificationTokenRepo.findByToken(code);
    if(token == null) {
      throw new InvalidTokenException("Invalid Token");
    }
    
    User user = token.getUser();
    Calendar calendar = Calendar.getInstance();
    if ((token.getExpirationTime().getTime() - calendar.getTime().getTime()) <= 0) {
      verificationTokenRepo.delete(token);
      throw new ExpiredTokenException("expired Token");
    }
    user.setEnabled(true);
    userRep.save(user);
    return user;
  }
}
