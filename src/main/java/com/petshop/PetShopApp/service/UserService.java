package com.petshop.PetShopApp.service;

import com.petshop.PetShopApp.entity.Role;
import com.petshop.PetShopApp.entity.User;
import com.petshop.PetShopApp.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import java.util.Collection; // Collection import'u eklendi
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors; // Collectors import'u eklendi
@Service
@RequiredArgsConstructor
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;

    @Lazy
    private final PasswordEncoder passwordEncoder;

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Arama hala 'username' sütununa göre yapılıyor, bu doğru.
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Kullanıcı bulunamadı: " + username));

        // UserDetails'i oluştururken 'principal' olarak e-postayı kullanalım.
        return new org.springframework.security.core.userdetails.User(
                user.getEmail(), // BURAYI TEKRAR getEmail() YAPTIK
                user.getPassword(),
                user.isEnabled(),
                true,
                true,
                true,
                mapRolesToAuthorities(user.getRoles())
        );
    }
    // Kullanıcının rollerini Spring Security'nin anladığı "GrantedAuthority" formatına çeviren metot.
    private Collection<? extends GrantedAuthority> mapRolesToAuthorities(Collection<Role> roles) {
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority(role.getName()))
                .collect(Collectors.toList());
    }

    public User saveUser(User user) {
        // Şifreyi kaydetmeden önce BCrypt ile hash'le
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        user.setEnabled(true); // Kullanıcıyı varsayılan olarak aktif yap
        return userRepository.save(user);
    }
    public List<User> findAllUsers() {
        return userRepository.findAll();
    }

    public Optional<User> findUserById(Long id) {
        return userRepository.findById(id);
    }

    // Şifre alanı boş gelirse mevcut şifreyi koruyan güncelleme metodu
    public void updateUser(User userForm) {
        User existingUser = userRepository.findById(userForm.getId()).orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        // Formdan gelen diğer bilgileri güncelle
        existingUser.setFullName(userForm.getFullName());
        existingUser.setEmail(userForm.getEmail());
        existingUser.setRoles(userForm.getRoles());
        existingUser.setEnabled(userForm.isEnabled());

        userRepository.save(existingUser);
    }

    public void deleteUserById(Long id) {
        userRepository.deleteById(id);
    }
    // UserService.java
    public long countUsers() {
        return userRepository.count();
    }
}
