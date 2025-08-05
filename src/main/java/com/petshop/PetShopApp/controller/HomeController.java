package com.petshop.PetShopApp.controller;

import com.petshop.PetShopApp.dto.UserRegistrationDto;
import com.petshop.PetShopApp.entity.Role;
import com.petshop.PetShopApp.entity.User;
import com.petshop.PetShopApp.repository.RoleRepository;
import com.petshop.PetShopApp.service.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.slf4j.Logger; // Import et
import org.slf4j.LoggerFactory; // Import et

import java.util.Set;

@Controller
@RequiredArgsConstructor
public class HomeController {

    private final ProductService productService;
    private final TestimonialService testimonialService;
    private final PetService petService;
    private static final Logger logger = LoggerFactory.getLogger(HomeController.class);
    private final ContactMessageService contactMessageService; // YENİ SERVİSİ ENJEKTE ET
    private final UserService userService; // UserService'i enjekte et
    private final RoleRepository roleRepository; // RoleRepository'yi enjekte et


    @GetMapping("/")
    public String homePage(Model model) {
        model.addAttribute("pageTitle", "Home");

        // ProductService'ten ilk 6 ürünü çekip model'e ekleyelim.
        // Bu metodu ProductService'e ekleyeceğiz.
        model.addAttribute("featuredProducts", productService.findTop6Products());

        // TestimonialService'ten tüm yorumları çekip model'e ekleyelim.
        model.addAttribute("testimonials", testimonialService.findAllTestimonials());

        // PetService'ten tüm hizmetleri çekip model'e ekleyelim.
        model.addAttribute("services", petService.findAllServices());

        return "index";
    }

    @GetMapping("/about")
    public String aboutPage(Model model) {
        model.addAttribute("pageTitle", "About Us");
        return "about";
    }

    @GetMapping("/contact")
    public String contactPage(Model model) {
        model.addAttribute("pageTitle", "Contact Us");
        return "contact";
    }

    @GetMapping("/login")
    public String loginPage(Model model) {
        model.addAttribute("pageTitle", "Login");
        return "login"; // templates/login.html dosyasını render et.
    }

    @GetMapping("/testimonial")
    public String testimonialPage(Model model) {
        model.addAttribute("pageTitle", "Müşteri Yorumları");
        model.addAttribute("testimonials", testimonialService.findAllTestimonials());
        return "testimonial"; // templates/testimonial.html dosyasını hedefler
    }

    @PostMapping("/contact")
    public String handleContactForm(@RequestParam("name") String name,
                                    @RequestParam("email") String email,
                                    @RequestParam("subject") String subject,
                                    @RequestParam("message") String message,
                                    RedirectAttributes redirectAttributes) {

        // Formdan gelen verilerle yeni bir ContactMessage nesnesi oluştur
        ContactMessage contactMessage = new ContactMessage();
        contactMessage.setName(name);
        contactMessage.setEmail(email);
        contactMessage.setSubject(subject);
        contactMessage.setMessage(message);

        // Servis aracılığıyla bu nesneyi veritabanına kaydet
        contactMessageService.saveMessage(contactMessage);

        redirectAttributes.addFlashAttribute("successMessage", "Mesajınız başarıyla alınmıştır. En kısa sürede geri dönüş yapacağız.");

        return "redirect:/contact";
    }
    // 1. Kayıt formunu göstermek için GET metodu
    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("userDto", new UserRegistrationDto());
        model.addAttribute("pageTitle", "Kayıt Ol");
        return "register"; // Bu HTML'i oluşturacağız
    }

    // 2. Kayıt formunu işlemek için POST metodu
    @PostMapping("/register")
    public String registerUserAccount(@ModelAttribute("userDto") UserRegistrationDto userDto, Model model) {
        // Şifrelerin eşleşip eşleşmediğini kontrol et
        if (!userDto.getPassword().equals(userDto.getConfirmPassword())) {
            model.addAttribute("passwordError", "Şifreler eşleşmiyor!");
            return "register";
        }

        // DTO'dan Entity'e veri aktarımı
        User newUser = new User();
        newUser.setUsername(userDto.getUsername());
        newUser.setEmail(userDto.getEmail());
        newUser.setFullName(userDto.getFullName());
        newUser.setPassword(userDto.getPassword()); // Şifre hash'leme işlemi serviste yapılacak

        // Yeni kullanıcıya varsayılan olarak "ROLE_USER" rolünü ata
        Role userRole = roleRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new RuntimeException("Hata: ROLE_USER rolü bulunamadı."));
        newUser.setRoles(Set.of(userRole));

        // Kullanıcıyı servise göndererek kaydet
        userService.saveUser(newUser);

        // Başarılı kayıt sonrası kullanıcıyı bilgilendir ve giriş sayfasına yönlendir
        return "redirect:/login?registrationSuccess=true";
    }
}
