package org.example.demo.controller;

import jakarta.servlet.ServletContext;
import jakarta.validation.Valid;
import org.example.demo.model.Gadget;
import org.example.demo.service.GadgetService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

@Controller
@RequestMapping("/gadgets")
public class GadgetController {

    @Autowired private GadgetService gadgetService;
    @Autowired private ServletContext servletContext;

    @GetMapping
    public String list(@RequestParam(value = "search", required = false) String search, Model model) {
        model.addAttribute("list", gadgetService.search(search));
        model.addAttribute("searchKeyword", search);
        return "product-list";
    }

    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("gadget", new Gadget());
        return "gadget-form";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("gadget") Gadget gadget,
                       BindingResult result,
                       @RequestParam("imageFile") MultipartFile file) {

        if (result.hasErrors()) return "gadget-form";

        // Xử lý Upload ảnh
        if (!file.isEmpty()) {
            try {
                String fileName = UUID.randomUUID() + "_" + file.getOriginalFilename();
                String uploadPath = servletContext.getRealPath("/resources/img/");
                File dir = new File(uploadPath);
                if (!dir.exists()) dir.mkdirs();

                file.transferTo(new File(uploadPath + fileName));
                gadget.setProductImage(fileName);
            } catch (IOException e) { e.printStackTrace(); }
        } else if (gadget.getId() != null) {
            // Giữ lại ảnh cũ nếu đang cập nhật mà không chọn ảnh mới
            Gadget old = gadgetService.getById(gadget.getId());
            gadget.setProductImage(old.getProductImage());
        }

        if (gadget.getId() == null) gadgetService.add(gadget);
        else gadgetService.update(gadget);

        return "redirect:/gadgets";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable("id") Long id, Model model) {
        model.addAttribute("gadget", gadgetService.getById(id));
        return "gadget-form";
    }

    @GetMapping("/delete/{id}")
    public String delete(@PathVariable("id") Long id) {
        gadgetService.delete(id);
        return "redirect:/gadgets"; // Sau khi xoá phải chuyển hướng về danh sách
    }
}