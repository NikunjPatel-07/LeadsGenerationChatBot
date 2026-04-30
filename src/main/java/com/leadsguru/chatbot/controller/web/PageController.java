package com.leadsguru.chatbot.controller.web;

import com.leadsguru.chatbot.entity.*;
import com.leadsguru.chatbot.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class PageController {

    private final ServicePackageRepository servicePackageRepository;
    private final TestimonialRepository testimonialRepository;
    private final FaqRepository faqRepository;

    @GetMapping({"/", "/index"})
    public String home(Model model) {
        model.addAttribute("services", servicePackageRepository.findByActiveTrueOrderByDisplayOrderAsc());
        model.addAttribute("testimonials", testimonialRepository.findByActiveTrueOrderByDisplayOrderAsc());
        model.addAttribute("faqs", faqRepository.findByActiveTrueOrderByDisplayOrderAsc());
        model.addAttribute("pageTitle", "LeadsGuru - AI-Powered Business Growth Platform");
        model.addAttribute("metaDescription", "Transform your online business with LeadsGuru. AI-powered lead generation, affiliate marketing tools, and sales funnels to scale your income.");
        return "index";
    }

    @GetMapping("/about")
    public String about(Model model) {
        model.addAttribute("pageTitle", "About LeadsGuru - Our Mission & Vision");
        model.addAttribute("metaDescription", "Learn about LeadsGuru's mission to empower entrepreneurs with cutting-edge AI tools for online business growth.");
        return "about";
    }

    @GetMapping("/services")
    public String services(Model model) {
        model.addAttribute("services", servicePackageRepository.findByActiveTrueOrderByDisplayOrderAsc());
        model.addAttribute("pageTitle", "Our Services - LeadsGuru");
        model.addAttribute("metaDescription", "Explore LeadsGuru's comprehensive suite of online business tools including lead generation, sales funnels, and affiliate marketing.");
        return "services";
    }

    @GetMapping("/affiliate")
    public String affiliate(Model model) {
        model.addAttribute("pageTitle", "Affiliate Program - Earn 40% Commission | LeadsGuru");
        model.addAttribute("metaDescription", "Join the LeadsGuru affiliate program and earn 40% recurring commission. Promote the best online business tools and grow your passive income.");
        return "affiliate";
    }

    @GetMapping("/faq")
    public String faq(Model model) {
        model.addAttribute("faqs", faqRepository.findByActiveTrueOrderByDisplayOrderAsc());
        model.addAttribute("categories", faqRepository.findAllActiveCategories());
        model.addAttribute("pageTitle", "FAQ - Frequently Asked Questions | LeadsGuru");
        model.addAttribute("metaDescription", "Find answers to common questions about LeadsGuru's services, pricing, affiliate program, and getting started.");
        return "faq";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("pageTitle", "Contact Us - LeadsGuru Support");
        model.addAttribute("metaDescription", "Get in touch with the LeadsGuru team. We're here to help you grow your online business.");
        return "contact";
    }

    @GetMapping("/login")
    public String login(Model model) {
        model.addAttribute("pageTitle", "Login - LeadsGuru");
        return "login";
    }

    @GetMapping("/register")
    public String register(Model model) {
        model.addAttribute("pageTitle", "Register - LeadsGuru");
        return "register";
    }

    @GetMapping("/pricing")
    public String pricing(Model model) {
        model.addAttribute("services", servicePackageRepository.findByActiveTrueOrderByDisplayOrderAsc());
        model.addAttribute("pageTitle", "Pricing Plans - LeadsGuru");
        model.addAttribute("metaDescription", "Choose the perfect LeadsGuru plan for your business. From Starter to Elite, we have options for every entrepreneur.");
        return "pricing";
    }

    @GetMapping("/admin/dashboard")
    public String adminDashboard(Model model) {
        model.addAttribute("pageTitle", "Admin Dashboard - LeadsGuru");
        return "admin/dashboard";
    }
}
