package vn.iotstar.controller.admin;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import vn.iotstar.entity.Video;
import vn.iotstar.service.VideoService;

@Controller
@RequestMapping("/admin/videos")
public class AdminVideoController {

    @Autowired
    private VideoService service;

    @GetMapping
    public String list(@RequestParam(defaultValue = "") String q,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       Model model) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("id").descending());
        Page<Video> p = service.search(q, pageable);
        model.addAttribute("page", p);
        model.addAttribute("items", p.getContent());
        model.addAttribute("q", q);
        return "admin/videos/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("item", new Video());
        return "admin/videos/form";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable int id, Model model) {
        Video v = service.findById(id).orElseThrow();
        model.addAttribute("item", v);
        return "admin/videos/form";
    }

    @PostMapping
    public String create(@ModelAttribute("item") Video item) {
        service.save(item);
        return "redirect:/admin/videos";
    }

    @PostMapping("/{id}")
    public String update(@PathVariable int id, @ModelAttribute("item") Video item) {
        item.setId(id);
        service.save(item);
        return "redirect:/admin/videos";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable int id) {
        service.deleteById(id);
        return "redirect:/admin/videos";
    }
}
