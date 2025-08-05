package com.petshop.PetShopApp.controller;

import com.petshop.PetShopApp.entity.*;
import com.petshop.PetShopApp.repository.RoleRepository;
import com.petshop.PetShopApp.service.*;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin")
@RequiredArgsConstructor
public class AdminController {

    private final ProductService productService;
    private final CategoryService categoryService;
    private final PetService petService;
    private final BlogPostService blogPostService;
    private final ContactMessageService contactMessageService;// ContactMessageService'i enjekte et
    private  final UserService userService;
    private final RoleRepository roleRepository;

    @GetMapping
    public String adminDashboard(Model model, HttpServletRequest request) {
        model.addAttribute("pageTitle", "Ana Panel");
        model.addAttribute("currentUri", request.getRequestURI());

        // --- YENİ İSTATİSTİK VERİLERİ ---
        model.addAttribute("totalProducts", productService.countProducts()); // Bu metodu ekleyeceğiz
        model.addAttribute("totalUsers", userService.countUsers());       // Bu metodu ekleyeceğiz
        model.addAttribute("totalMessages", contactMessageService.countMessages()); // Bu metodu ekleyeceğiz

        // Son 5 mesajı listelemek için (eğer varsa)
        model.addAttribute("latestMessages", contactMessageService.findLatestMessages(5)); // Bu metodu ekleyeceğiz

        return "admin/dashboard";
    }

    @GetMapping("/products")
    public String listProducts(Model model, HttpServletRequest request) { // HttpServletRequest parametresini ekle
        model.addAttribute("pageTitle", "Ürün Listesi");
        model.addAttribute("products", productService.findAllProducts());
        model.addAttribute("currentUri", request.getRequestURI()); // Mevcut URI'yi model'e ekle
        return "admin/product-list";
    }

    // 1. Yeni ürün ekleme formunu göstermek için GET metodu
    @GetMapping("/products/new")
    public String showNewProductForm(Model model, HttpServletRequest request) {
        model.addAttribute("pageTitle", "Yeni Ürün Ekle");
        model.addAttribute("currentUri", request.getRequestURI());

        // Forma boş bir Product nesnesi gönderiyoruz ki Thymeleaf alanları bağlayabilsin.
        model.addAttribute("product", new Product());

        // Formdaki kategori dropdown'ını doldurmak için tüm kategorileri gönderiyoruz.
        model.addAttribute("categories", categoryService.findAllCategories());

        return "admin/product-form"; // Bu HTML dosyasını birazdan oluşturacağız
    }

    @PostMapping("/products/save")
    public String saveProduct(@ModelAttribute("product") Product product) {
        // MultipartFile parametresi ve dosya kaydetme mantığı kaldırıldı.
        // Gelen ürün nesnesi doğrudan kaydediliyor.
        productService.saveProduct(product);
        return "redirect:/admin/products";
    }

    @GetMapping("/products/edit/{id}")
    public String showEditProductForm(@PathVariable("id") Long id, Model model, HttpServletRequest request) {
        // 1. Servis aracılığıyla ID'ye göre ürünü bul. Bulamazsan hata fırlat.
        Product product = productService.findProductById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid product Id:" + id));

        // 2. Model'e gerekli nesneleri ekle.
        model.addAttribute("pageTitle", "Ürünü Düzenle");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("product", product); // Bu sefer DOLU bir Product nesnesi gönderiyoruz.
        model.addAttribute("categories", categoryService.findAllCategories());

        // 3. Yeni ürün ekleme formuyla aynı HTML'i kullan.
        return "admin/product-form";
    }

    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable("id") Long id) {
        // Servis aracılığıyla ID'ye göre ürünü sil.
        productService.deleteProductById(id);

        // Silme işlemi bittikten sonra kullanıcıyı ürün listesi sayfasına geri yönlendir.
        return "redirect:/admin/products";
    }

    // 1. Tüm kategorileri listeleyen sayfayı göster
    @GetMapping("/categories")
    public String listCategories(Model model, HttpServletRequest request) {
        model.addAttribute("pageTitle", "Kategori Listesi");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("categories", categoryService.findAllCategories());
        return "admin/category-list"; // Bu HTML'i oluşturacağız
    }

    // 2. Yeni kategori ekleme formunu göster
    @GetMapping("/categories/new")
    public String showNewCategoryForm(Model model, HttpServletRequest request) {
        model.addAttribute("pageTitle", "Yeni Kategori Ekle");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("category", new Category());
        return "admin/category-form"; // Bu HTML'i oluşturacağız
    }

    // 3. Yeni kategori veya güncellenen kategoriyi kaydet
    @PostMapping("/categories/save")
    public String saveCategory(@ModelAttribute("category") Category category) {
        categoryService.saveCategory(category);
        return "redirect:/admin/categories";
    }

    // 4. Kategori düzenleme formunu göster
    @GetMapping("/categories/edit/{id}")
    public String showEditCategoryForm(@PathVariable("id") Long id, Model model, HttpServletRequest request) {
        Category category = categoryService.findById(id) // Bu metodu servise ekleyeceğiz
                .orElseThrow(() -> new IllegalArgumentException("Geçersiz Kategori Id:" + id));
        model.addAttribute("pageTitle", "Kategoriyi Düzenle");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("category", category);
        return "admin/category-form";
    }

    // 5. Kategoriyi sil
    @GetMapping("/categories/delete/{id}")
    public String deleteCategory(@PathVariable("id") Long id) {
        categoryService.deleteById(id); // Bu metodu servise ekleyeceğiz
        return "redirect:/admin/categories";
    }

    @GetMapping("/services")
    public String listServices(Model model, HttpServletRequest request) {
        model.addAttribute("pageTitle", "Hizmet Listesi");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("services", petService.findAllServices());
        return "admin/service-list"; // Yeni HTML dosyası
    }

    @GetMapping("/services/new")
    public String showNewServiceForm(Model model, HttpServletRequest request) {
        model.addAttribute("pageTitle", "Yeni Hizmet Ekle");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("service", new Service());
        return "admin/service-form"; // Yeni HTML dosyası
    }

    @PostMapping("/services/save")
    public String saveService(@ModelAttribute("service") Service service) {
        petService.saveService(service); // Bu metodu servise ekleyeceğiz
        return "redirect:/admin/services";
    }

    @GetMapping("/services/edit/{id}")
    public String showEditServiceForm(@PathVariable("id") Long id, Model model, HttpServletRequest request) {
        Service service = petService.findById(id).orElseThrow(() -> new IllegalArgumentException("Geçersiz Hizmet Id:" + id)); // Bu metodu servise ekleyeceğiz
        model.addAttribute("pageTitle", "Hizmeti Düzenle");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("service", service);
        return "admin/service-form";
    }

    @GetMapping("/services/delete/{id}")
    public String deleteService(@PathVariable("id") Long id) {
        petService.deleteById(id); // Bu metodu servise ekleyeceğiz
        return "redirect:/admin/services";
    }

    @GetMapping("/blog")
    public String listBlogPosts(Model model, HttpServletRequest request) {
        model.addAttribute("pageTitle", "Blog Yazıları");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("posts", blogPostService.findAllBlogPosts());
        return "admin/blog-list";
    }

    @GetMapping("/blog/new")
    public String showNewBlogPostForm(Model model, HttpServletRequest request) {
        model.addAttribute("pageTitle", "Yeni Blog Yazısı Ekle");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("post", new BlogPost());
        return "admin/blog-form";
    }

    @PostMapping("/blog/save")
    public String saveBlogPost(@ModelAttribute("post") BlogPost post) {
        blogPostService.saveBlogPost(post); // Bu metodu servise ekleyeceğiz
        return "redirect:/admin/blog";
    }

    @GetMapping("/blog/edit/{id}")
    public String showEditBlogPostForm(@PathVariable("id") Long id, Model model, HttpServletRequest request) {
        BlogPost post = blogPostService.findBlogPostById(id).orElseThrow(() -> new IllegalArgumentException("Geçersiz Yazı Id:" + id));
        model.addAttribute("pageTitle", "Blog Yazısını Düzenle");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("post", post);
        return "admin/blog-form";
    }

    @GetMapping("/blog/delete/{id}")
    public String deleteBlogPost(@PathVariable("id") Long id) {
        blogPostService.deleteBlogPostById(id); // Bu metodu servise ekleyeceğiz
        return "redirect:/admin/blog";
    }

    @GetMapping("/messages")
    public String listMessages(Model model, HttpServletRequest request) {
        model.addAttribute("pageTitle", "Gelen Kutusu");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("messages", contactMessageService.findAllMessages());
        return "admin/message-list"; // Yeni HTML dosyası
    }

    @GetMapping("/messages/delete/{id}")
    public String deleteMessage(@PathVariable("id") Long id) {
        contactMessageService.deleteMessageById(id);
        return "redirect:/admin/messages";
    }
    @GetMapping("/users")
    public String listUsers(Model model, HttpServletRequest request) {
        model.addAttribute("pageTitle", "Kullanıcı Listesi");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("users", userService.findAllUsers()); // Bu metodu servise ekleyeceğiz
        return "admin/user-list"; // Yeni HTML dosyası
    }

    @GetMapping("/users/edit/{id}")
    public String showEditUserForm(@PathVariable("id") Long id, Model model, HttpServletRequest request) {
        User user = userService.findUserById(id).orElseThrow(() -> new IllegalArgumentException("Geçersiz Kullanıcı Id:" + id)); // Bu metodu servise ekleyeceğiz
        model.addAttribute("pageTitle", "Kullanıcıyı Düzenle");
        model.addAttribute("currentUri", request.getRequestURI());
        model.addAttribute("user", user);
        model.addAttribute("allRoles", roleRepository.findAll()); // Formda rolleri listelemek için
        return "admin/user-form"; // Yeni HTML dosyası
    }

    @PostMapping("/users/save")
    public String saveUser(@ModelAttribute("user") User user) {
        // Bu metot şifre güncellemesi yapmadığı için dikkatli kullanılmalı.
        // Şifre alanı boş gelirse, mevcut şifreyi koruyacak bir mantık eklemek daha doğru olur.
        // Şimdilik sadece rol ve diğer bilgileri güncelleyelim.
        userService.updateUser(user); // Bu metodu servise ekleyeceğiz
        return "redirect:/admin/users";
    }

    @GetMapping("/users/delete/{id}")
    public String deleteUser(@PathVariable("id") Long id) {
        userService.deleteUserById(id); // Bu metodu servise ekleyeceğiz
        return "redirect:/admin/users";
    }

}
