package vn.iotstar.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.StringUtils;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import vn.iotstar.entity.Category;
import vn.iotstar.service.CategoryService;

@Controller
@RequestMapping("/admin/categories")
public class AdminCategoryController {

    @Autowired
    private CategoryService service;

    // LIST + SEARCH + PAGINATION
    @GetMapping
    public String list(@RequestParam(defaultValue = "") String q,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       Model model) {

        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Category> p = service.search(q, pageable);

        model.addAttribute("page", p);
        model.addAttribute("items", p.getContent());
        model.addAttribute("q", q);
        model.addAttribute("headers", java.util.List.of("ID", "Name", "Images"));

        return "admin/categories/list"; // trỏ đến list.jsp
    }

    // SHOW CREATE FORM
    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("item", new Category());
        return "admin/categories/form"; // trỏ đến form.jsp
    }

    // CREATE
    @PostMapping
    public String create(@Valid @ModelAttribute("item") Category item, BindingResult result) {
        if (result.hasErrors()) return "admin/categories/form";

        if (!StringUtils.hasText(item.getCategoryName())) {
            result.rejectValue("categoryName", "NotBlank", "Tên danh mục không được để trống");
            return "admin/categories/form";
        }
        service.save(item);
        return "redirect:/admin/categories";
    }

    // SHOW EDIT FORM
    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable int id, Model model) {
        Category item = service.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Category not found"));
        model.addAttribute("item", item);
        return "admin/categories/form";
    }

    // UPDATE
    @PostMapping("/{id}")
    public String update(@PathVariable int id,
                         @Valid @ModelAttribute("item") Category item,
                         BindingResult result) {
        if (result.hasErrors()) return "admin/categories/form";

        item.setId(id);
        service.save(item);
        return "redirect:/admin/categories";
    }

    // DELETE
    @PostMapping("/{id}/delete")
    public String delete(@PathVariable int id) {
        service.deleteById(id);
        return "redirect:/admin/categories";
    }
}
