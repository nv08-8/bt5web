package vn.iostar.controller;

import vn.iostar.dto.ProfileForm;
import vn.iostar.entity.User;
import vn.iostar.repository.UserRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequiredArgsConstructor
public class ProfileController {
    @Autowired
    private UserRepository userRepository;

    @Value("${upload.path}")
    private String uploadDir; // lấy từ application.properties

    @GetMapping("/profile")
    public String profileForm(Model model) {
        User user = userRepository.findById(1L).orElse(new User());
        if (user.getUsername() == null) {
            user.setUsername("nhu");
            userRepository.save(user);
        }
        ProfileForm form = new ProfileForm();
        form.setFullname(user.getFullname());
        form.setUsername(user.getUsername());
        form.setPhone(user.getPhone());
        model.addAttribute("user", user);
        model.addAttribute("form", form);
        return "/WEB-INF/views/profile.jsp";
    }

    @PostMapping("/profile")
    public String updateProfile(@Valid @ModelAttribute("form") ProfileForm form,
                                BindingResult errors,
                                Model model) {
        User user = userRepository.findById(1L).orElse(new User());
        user.setId(1L);

        MultipartFile img = form.getImage();
        System.out.println("Uploaded file: " + (img != null ? img.getOriginalFilename() : "null"));
        System.out.println("Empty? " + (img == null || img.isEmpty()));

        if (img != null && !img.isEmpty()) {
            try {
                // Tạo thư mục nếu chưa tồn tại
                Path uploadPath = Paths.get(uploadDir);
                if (!Files.exists(uploadPath)) {
                    Files.createDirectories(uploadPath);
                }

                // Tạo tên file duy nhất
                String filename = System.currentTimeMillis() + "_" + img.getOriginalFilename();
                Path target = uploadPath.resolve(filename);

                // Lưu file ra ổ đĩa
                img.transferTo(target.toFile());

                // Lưu tên file vào DB (để show qua /uploads/**)
                user.setImagePath(filename);

            } catch (Exception ex) {
                errors.rejectValue("image", "upload", "Upload ảnh thất bại: " + ex.getMessage());
                model.addAttribute("user", user);
                return "/WEB-INF/views/profile.jsp";
            }
        }

        // Cập nhật các field khác
        user.setFullname(form.getFullname());
        user.setPhone(form.getPhone());
        userRepository.save(user);

        return "redirect:/profile?success";
    }

    @GetMapping("/users")
    public String listUsers(Model model) {
        model.addAttribute("users", userRepository.findAll());
        return "/WEB-INF/views/users.jsp";
    }
}
