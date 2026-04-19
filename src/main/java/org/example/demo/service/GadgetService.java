package org.example.demo.service;

import org.example.demo.model.Gadget;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class GadgetService {
    private final List<Gadget> gadgets = new ArrayList<>();
    private long currentId = 1;

    public GadgetService() {
        // Dữ liệu mẫu khởi tạo
        gadgets.add(new Gadget(currentId++, "iPhone 15 Pro", "Apple", 10, "iphone.jpg"));
        gadgets.add(new Gadget(currentId++, "Galaxy S24 Ultra", "Samsung", 5, "anh1.png"));
        gadgets.add(new Gadget(currentId++, "MacBook M3", "Apple", 3, "macbook.jpg"));
    }

    public List<Gadget> getAll() { return gadgets; }

    public void add(Gadget gadget) {
        gadget.setId(currentId++);
        gadgets.add(gadget);
    }

    public Gadget getById(Long id) {
        return gadgets.stream().filter(g -> g.getId().equals(id)).findFirst().orElse(null);
    }

    public void update(Gadget updatedGadget) {
        for (int i = 0; i < gadgets.size(); i++) {
            if (gadgets.get(i).getId().equals(updatedGadget.getId())) {
                gadgets.set(i, updatedGadget);
                return;
            }
        }
    }

    public void delete(Long id) {
        gadgets.removeIf(g -> g.getId().equals(id));
    }

    public List<Gadget> search(String keyword) {
        if (keyword == null || keyword.isBlank()) return gadgets;
        String kw = keyword.toLowerCase();
        return gadgets.stream()
                .filter(g -> g.getProductName().toLowerCase().contains(kw)
                        || g.getBrand().toLowerCase().contains(kw))
                .collect(Collectors.toList());
    }
}