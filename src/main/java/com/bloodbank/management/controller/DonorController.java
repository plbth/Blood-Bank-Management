package com.bloodbank.management.controller;

import com.bloodbank.management.entity.Donor;
import com.bloodbank.management.service.DonorService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/donors")
public class DonorController {

    @Autowired
    private DonorService donorService;

    @GetMapping
    public String listDonors(Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("donors", donorService.findAllDonors());
        return "donors";
    }

    @GetMapping("/new")
    public String addDonorForm(Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        model.addAttribute("donor", new Donor());
        return "add-donor";
    }

    @PostMapping("/save")
    public String saveDonor(@ModelAttribute("donor") Donor donor, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        donorService.saveDonor(donor);
        return "redirect:/donors";
    }

    @GetMapping("/edit/{id}")
    public String editDonorForm(@PathVariable Long id, Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        Donor donor = donorService.findDonorById(id).orElseThrow(() -> new IllegalArgumentException("Invalid donor Id:" + id));
        model.addAttribute("donor", donor);
        return "update-donor";
    }

    @PostMapping("/update/{id}")
    public String updateDonor(@PathVariable Long id, @ModelAttribute("donor") Donor donor, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        donor.setDonorId(id);
        donorService.saveDonor(donor);
        return "redirect:/donors";
    }

    @GetMapping("/delete/{id}")
    public String deleteDonor(@PathVariable Long id, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        donorService.deleteDonor(id);
        return "redirect:/donors";
    }

    @GetMapping("/search")
    public String searchDonors(@RequestParam("bloodType") String bloodType, Model model, HttpSession session) {
        if (session.getAttribute("user") == null) {
            return "redirect:/login";
        }
        List<Donor> searchResults = donorService.searchByBloodType(bloodType);
        model.addAttribute("donors", searchResults);
        model.addAttribute("searchQuery", bloodType);
        return "donors";
    }
}
