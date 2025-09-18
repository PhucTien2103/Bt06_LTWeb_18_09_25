package vn.iotstar.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import vn.iotstar.entity.User;
import vn.iotstar.service.UserService;

@Controller
@RequestMapping("/admin/users")
public class AdminUserController {

    @Autowired
    private UserService service;

    // LIST + SEARCH + PAGINATION
    @GetMapping
    public String list(@RequestParam(defaultValue = "") String q,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       Model model) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<User> p = service.search(q, pageable);

        model.addAttribute("page", p);
        model.addAttribute("items", p.getContent());
        model.addAttribute("q", q);
        return "admin/users/list";
    }

    // SHOW CREATE FORM
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("item", new User());
        return "admin/users/form";
    }

    // CREATE
    @PostMapping
    public String create(@Valid @ModelAttribute("item") User item, BindingResult result) {
        if (result.hasErrors()) return "admin/users/form";
        if (!StringUtils.hasText(item.getUsername())) {
            result.rejectValue("username", "NotBlank", "Username không được để trống");
            return "admin/users/form";
        }
        if (!StringUtils.hasText(item.getPassword())) {
            result.rejectValue("password", "NotBlank", "Password không được để trống");
            return "admin/users/form";
        }
        service.save(item);
        return "redirect:/admin/users";
    }

    // SHOW EDIT FORM
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable int id, Model model) {
        User item = service.findById(id).orElseThrow(() -> new IllegalArgumentException("User not found"));
        model.addAttribute("item", item);
        return "admin/users/form";
    }

    // UPDATE
    @PostMapping("/{id}")
    public String update(@PathVariable int id,
                         @Valid @ModelAttribute("item") User item,
                         BindingResult result) {
        if (result.hasErrors()) return "admin/users/form";
        item.setId(id);
        service.save(item);
        return "redirect:/admin/users";
    }

    // DELETE
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable int id) {
        service.deleteById(id);
        return "redirect:/admin/users";
    }
}
