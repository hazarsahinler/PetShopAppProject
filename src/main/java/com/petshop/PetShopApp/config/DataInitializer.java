package com.petshop.PetShopApp.config;



import com.petshop.PetShopApp.entity.*;
import com.petshop.PetShopApp.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;
    private final ServiceRepository serviceRepository;
    private final TestimonialRepository testimonialRepository;
    private final BlogPostRepository blogPostRepository;
    private final RoleRepository roleRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;


    @Override
    public void run(String... args) throws Exception {
        // --- Kategorileri Oluştur ---
        if (categoryRepository.count() == 0) {
            Category mamaKategorisi = new Category();
            mamaKategorisi.setName("Mama");

            Category oyuncakKategorisi = new Category();
            oyuncakKategorisi.setName("Oyuncak");

            Category saglikKategorisi = new Category();
            saglikKategorisi.setName("Sağlık");

            categoryRepository.saveAll(List.of(mamaKategorisi, oyuncakKategorisi, saglikKategorisi));
        }

        // --- Ürünleri Oluştur ---
        if (productRepository.count() == 0) {
            Category mama = categoryRepository.findByName("Mama").orElse(null);
            Category oyuncak = categoryRepository.findByName("Oyuncak").orElse(null);

            Product urun1 = new Product();
            urun1.setName("Premium Köpek Maması");
            urun1.setDescription("Yetişkin köpekler için yüksek kaliteli kuru mama.");
            urun1.setPrice(new BigDecimal("750.50"));
            urun1.setStockQuantity(100);
            urun1.setImageUrl("/img/product-1.png");
            urun1.setCategory(mama);

            Product urun2 = new Product();
            urun2.setName("İnteraktif Kedi Oyuncağı");
            urun2.setDescription("Kedinizin ilgisini çekecek ve onu aktif tutacak eğlenceli bir oyuncak.");
            urun2.setPrice(new BigDecimal("249.99"));
            urun2.setStockQuantity(150);
            urun2.setImageUrl("/img/product-2.png");
            urun2.setCategory(oyuncak);

            Product urun3 = new Product();
            urun3.setName("Balık Yemi");
            urun3.setDescription("Tüm tropikal balıklar için besleyici pul yem.");
            urun3.setPrice(new BigDecimal("99.00"));
            urun3.setStockQuantity(200);
            urun3.setImageUrl("/img/product-3.png");
            urun3.setCategory(mama);

            Product urun4 = new Product();
            urun4.setName("Çiğneme Kemiği");
            urun4.setDescription("Her boyuttan köpek için dayanıklı çiğneme oyuncağı.");
            urun4.setPrice(new BigDecimal("125.00"));
            urun4.setStockQuantity(80);
            urun4.setImageUrl("/img/product-4.png");
            urun4.setCategory(oyuncak);

            productRepository.saveAll(List.of(urun1, urun2, urun3, urun4));
        }

        // --- Hizmetleri Oluştur ---
        if (serviceRepository.count() == 0) {
            Service hizmet1 = new Service();
            hizmet1.setName("Evcil Hayvan Pansiyonu");
            hizmet1.setDescription("Siz uzaktayken evcil hayvanlarınız için güvenli ve konforlu konaklama imkanları.");
            hizmet1.setPrice(new BigDecimal("500.00"));
            // Resimler için genel ikonları veya gerçek resim yollarını kullanabiliriz.
            // Şimdilik temanın kendi resimlerini kullanalım, img/service-1.jpg gibi bir dosya yoksa bile yolunu belirtelim.
            // hizmet1.setImageUrl("/img/service-1.jpg");

            Service hizmet2 = new Service();
            hizmet2.setName("Pet Kuaför");
            hizmet2.setDescription("Evcil dostunuzun temiz ve sağlıklı kalması için profesyonel tüy kesimi ve bakım hizmetleri.");
            hizmet2.setPrice(new BigDecimal("350.00"));
            // hizmet2.setImageUrl("/img/service-2.jpg");

            serviceRepository.saveAll(List.of(hizmet1, hizmet2));
        }

        // --- Müşteri Yorumlarını Oluştur ---
        if (testimonialRepository.count() == 0) {
            Testimonial yorum1 = new Testimonial();
            yorum1.setClientName("Ayşe Yılmaz");
            yorum1.setComment("Harika bir hizmet! Köpeğim Max buraya gelmeye bayılıyor. Personel çok cana yakın ve profesyonel. Şiddetle tavsiye ederim!");
            yorum1.setImageUrl("/img/testimonial-1.jpg");

            Testimonial yorum2 = new Testimonial();
            yorum2.setClientName("Mehmet Kaya");
            yorum2.setComment("Şehirdeki en iyi pet shop. Ürün çeşitliliği harika ve kuaför hizmeti birinci sınıf. Teşekkürler!");
            yorum2.setImageUrl("/img/testimonial-2.jpg");

            testimonialRepository.saveAll(List.of(yorum1, yorum2));
        }
        if (blogPostRepository.count() == 0) {
            BlogPost yazi1 = new BlogPost();
            yazi1.setTitle("Yavru Köpeğiniz İçin Doğru Mama Nasıl Seçilir?");
            yazi1.setContent("Yavru köpeğinizin sağlıklı gelişimi için mama seçimi kritik bir öneme sahiptir. Protein oranı yüksek, tahıl oranı düşük ve yavru köpeklere özel formüle edilmiş mamaları tercih etmelisiniz. Mama paketinin üzerindeki beslenme talimatlarına uymak da oldukça önemlidir.");
            yazi1.setImageUrl("/img/blog-1.jpg");
            // Yazar (author) kısmını şimdilik boş bırakıyoruz, güvenlik katmanını tamamladığımızda dolduracağız.

            BlogPost yazi2 = new BlogPost();
            yazi2.setTitle("Kedilerde Tüy Dökülmesini Azaltmanın 5 Yolu");
            yazi2.setContent("1. Düzenli Tarama: Kedinizi her gün tarayarak ölü tüylerden arındırın. 2. Kaliteli Beslenme: Omega-3 ve Omega-6 yağ asitleri içeren mamalar tüy sağlığını destekler. 3. Su Tüketimi: Yeterli su içtiğinden emin olun. 4. Stresi Azaltma: Oyun ve ilgiyle kedinizi stresten uzak tutun. 5. Veteriner Kontrolü: Aşırı dökülme bir sağlık sorununa işaret edebilir.");
            yazi2.setImageUrl("/img/blog-2.jpg");

            blogPostRepository.saveAll(List.of(yazi1, yazi2));
        }
        if (roleRepository.count() == 0) {
            Role adminRole = new Role();
            adminRole.setName("ROLE_ADMIN");
            roleRepository.save(adminRole);

            Role userRole = new Role();
            userRole.setName("ROLE_USER");
            roleRepository.save(userRole);
        }

        if (userRepository.count() == 0) {
            // 1. Önce veritabanından rolü bul.
            Role adminRole = roleRepository.findByName("ROLE_ADMIN").orElseThrow();

            // 2. Yeni bir kullanıcı nesnesi oluştur.
            User adminUser = new User();
            adminUser.setUsername("admin");
            adminUser.setEmail("admin@petshop.com");
            adminUser.setPassword(passwordEncoder.encode("admin123"));
            adminUser.setFullName("Admin User");
            adminUser.setEnabled(true);
            // DİKKAT: Bu aşamada henüz rolü atamıyoruz!

            // 3. Kullanıcıyı, rolleri OLMADAN veritabanına kaydet.
            // Bu, userRepository.save() işleminin hatasız çalışmasını sağlar.
            User savedAdmin = userRepository.save(adminUser);

            // 4. Artık veritabanında olan kullanıcıya ('savedAdmin') rolü ata.
            savedAdmin.setRoles(Set.of(adminRole));

            // 5. Rolü atanmış kullanıcıyı tekrar kaydet (güncelle).
            // Bu işlem, users_roles adındaki ara tabloya doğru kaydı atacaktır.
            userRepository.save(savedAdmin);
        }
        // Gerekli import'u ekle:

// ...

// --- Blog Yazılarını Oluştur ---
        if (blogPostRepository.count() == 0) {
            BlogPost yazi1 = new BlogPost();
            yazi1.setTitle("Yavru Köpeğiniz İçin Doğru Mama Nasıl Seçilir?");
            yazi1.setContent("Yavru köpeğinizin sağlıklı gelişimi için mama seçimi kritik bir öneme sahiptir. Protein oranı yüksek, tahıl oranı düşük ve yavru köpeklere özel formüle edilmiş mamaları tercih etmelisiniz. Mama paketinin üzerindeki beslenme talimatlarına uymak da oldukça önemlidir.");
            yazi1.setImageUrl("/img/blog-1.jpg");
            // Yaratılma tarihini manuel olarak set ediyoruz.
            yazi1.setCreatedAt(LocalDateTime.now().minusDays(5)); // Örn: 5 gün önce oluşturuldu

            BlogPost yazi2 = new BlogPost();
            yazi2.setTitle("Kedilerde Tüy Dökülmesini Azaltmanın 5 Yolu");
            yazi2.setContent("1. Düzenli Tarama: Kedinizi her gün tarayarak ölü tüylerden arındırın. 2. Kaliteli Beslenme: Omega-3 ve Omega-6 yağ asitleri içeren mamalar tüy sağlığını destekler. 3. Su Tüketimi: Yeterli su içtiğinden emin olun. 4. Stresi Azaltma: Oyun ve ilgiyle kedinizi stresten uzak tutun. 5. Veteriner Kontrolü: Aşırı dökülme bir sağlık sorununa işaret edebilir.");
            yazi2.setImageUrl("/img/blog-2.jpg");
            // Yaratılma tarihini manuel olarak set ediyoruz.
            yazi2.setCreatedAt(LocalDateTime.now().minusDays(2)); // Örn: 2 gün önce oluşturuldu

            blogPostRepository.saveAll(List.of(yazi1, yazi2));
        }
    }
}