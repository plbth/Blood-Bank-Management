package com.bloodbank.management.controller;

import com.bloodbank.management.entity.Inventory;
import com.bloodbank.management.service.InventoryService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/inventory")
public class InventoryController {

    @Autowired
    private InventoryService inventoryService;

    @GetMapping
    public String listInventory(Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("inventories", inventoryService.findAllInventory());
        return "inventory";
    }

    @GetMapping("/new")
    public String addInventoryForm(Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("inventory", new Inventory());
        return "add-inventory";
    }

    @PostMapping("/save")
    public String saveInventory(@ModelAttribute("inventory") Inventory inventory, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        inventoryService.saveInventory(inventory);
        return "redirect:/inventory";
    }

    @GetMapping("/edit/{id}")
    public String editInventoryForm(@PathVariable Long id, Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        Inventory inventory = inventoryService.findInventoryById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid inventory Id:" + id));
        model.addAttribute("inventory", inventory);
        return "update-inventory";
    }

    @PostMapping("/update/{id}")
    public String updateInventory(@PathVariable Long id, @ModelAttribute("inventory") Inventory inventory, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        inventory.setInventoryId(id);
        inventoryService.saveInventory(inventory);
        return "redirect:/inventory";
    }
}
