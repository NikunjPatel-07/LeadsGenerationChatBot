package com.leadsguru.chatbot.util;

import com.leadsguru.chatbot.entity.*;
import com.leadsguru.chatbot.repository.*;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Slf4j
@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepository;
    private final ServicePackageRepository servicePackageRepository;
    private final TestimonialRepository testimonialRepository;
    private final FaqRepository faqRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${app.admin.default-email}")
    private String adminEmail;

    @Value("${app.admin.default-password}")
    private String adminPassword;

    @Override
    @Transactional
    public void run(String... args) {
        initAdminUser();
        initServicePackages();
        initTestimonials();
        initFaqs();
        log.info("Data initialization completed");
    }

    private void initAdminUser() {
        if (!userRepository.existsByEmail(adminEmail)) {
            User admin = User.builder()
                    .email(adminEmail)
                    .password(passwordEncoder.encode(adminPassword))
                    .fullName("Admin User")
                    .role(User.Role.ADMIN)
                    .active(true)
                    .build();
            userRepository.save(admin);
            log.info("Admin user created: {}", adminEmail);
        }
    }

    private void initServicePackages() {
        if (servicePackageRepository.count() == 0) {
            servicePackageRepository.save(ServicePackage.builder()
                    .name("Starter")
                    .description("Perfect for beginners starting their online business journey")
                    .price(new BigDecimal("29.00"))
                    .billingCycle("monthly")
                    .features("Lead Generation Dashboard,Email Templates (10),Landing Page Builder,Basic Analytics,Community Access")
                    .displayOrder(1)
                    .active(true)
                    .build());

            servicePackageRepository.save(ServicePackage.builder()
                    .name("Pro")
                    .description("For serious entrepreneurs ready to scale their business")
                    .price(new BigDecimal("79.00"))
                    .billingCycle("monthly")
                    .features("Everything in Starter,Advanced Sales Funnels,Affiliate Tracking,Automation Workflows,Priority Support,A/B Testing,Custom Domains")
                    .popular(true)
                    .displayOrder(2)
                    .active(true)
                    .build());

            servicePackageRepository.save(ServicePackage.builder()
                    .name("Elite")
                    .description("Full agency suite for power users and teams")
                    .price(new BigDecimal("199.00"))
                    .billingCycle("monthly")
                    .features("Everything in Pro,White-Label Solution,API Access,Dedicated Account Manager,Team Collaboration,Advanced Reporting,Custom Integrations")
                    .displayOrder(3)
                    .active(true)
                    .build());

            log.info("Service packages initialized");
        }
    }

    private void initTestimonials() {
        if (testimonialRepository.count() == 0) {
            testimonialRepository.save(Testimonial.builder()
                    .name("Sarah Mitchell")
                    .title("Digital Marketing Consultant")
                    .company("GrowthStack Media")
                    .content("LeadsGuru transformed my agency. Within 3 months, I tripled my client base using their lead generation tools. The AI chatbot alone has saved me 20+ hours per week in client onboarding.")
                    .rating(5)
                    .displayOrder(1)
                    .active(true)
                    .build());

            testimonialRepository.save(Testimonial.builder()
                    .name("Marcus Chen")
                    .title("Affiliate Marketer")
                    .company("PassiveIncomePro")
                    .content("The affiliate program is incredible. I'm earning $4,200/month in recurring commissions just from referring other marketers. The 40% commission rate is the highest I've seen in the industry.")
                    .rating(5)
                    .displayOrder(2)
                    .active(true)
                    .build());

            testimonialRepository.save(Testimonial.builder()
                    .name("Emily Rodriguez")
                    .title("E-commerce Entrepreneur")
                    .company("ShopSmart Co.")
                    .content("I was skeptical at first, but LeadsGuru's sales funnel builder helped me increase my conversion rate from 2.1% to 7.8%. The ROI has been phenomenal - over 400% in the first quarter.")
                    .rating(5)
                    .displayOrder(3)
                    .active(true)
                    .build());

            testimonialRepository.save(Testimonial.builder()
                    .name("David Thompson")
                    .title("Business Coach")
                    .company("Thrive Academy")
                    .content("As a business coach, I recommend LeadsGuru to all my clients. The platform is intuitive, the support team is responsive, and the results speak for themselves. My clients average 150% growth in 6 months.")
                    .rating(5)
                    .displayOrder(4)
                    .active(true)
                    .build());

            log.info("Testimonials initialized");
        }
    }

    private void initFaqs() {
        if (faqRepository.count() == 0) {
            faqRepository.save(Faq.builder()
                    .question("What is LeadsGuru and how does it work?")
                    .answer("LeadsGuru is an AI-powered platform designed to help entrepreneurs and marketers grow their online businesses. We provide tools for lead generation, sales funnel creation, affiliate marketing, and business automation. Simply sign up, choose your plan, and start using our intuitive dashboard to attract, convert, and retain customers.")
                    .category("General")
                    .tags("getting started,overview,what is")
                    .displayOrder(1)
                    .active(true)
                    .build());

            faqRepository.save(Faq.builder()
                    .question("How much does LeadsGuru cost?")
                    .answer("We offer three plans: Starter at $29/month for beginners, Pro at $79/month for growing businesses (our most popular plan), and Elite at $199/month for agencies and power users. All plans include a 14-day free trial with no credit card required. Annual billing saves you 20%.")
                    .category("Pricing")
                    .tags("pricing,cost,plans,subscription")
                    .displayOrder(2)
                    .active(true)
                    .build());

            faqRepository.save(Faq.builder()
                    .question("Can I really make money with the affiliate program?")
                    .answer("Absolutely! Our affiliate program pays 40% recurring commission on every referral. This means if you refer someone to our Pro plan ($79/month), you earn $31.60 every month they remain a customer. Top affiliates earn $5,000-$15,000+ per month. We provide marketing materials, tracking tools, and dedicated affiliate support.")
                    .category("Affiliate")
                    .tags("affiliate,commission,earn money,referral")
                    .displayOrder(3)
                    .active(true)
                    .build());

            faqRepository.save(Faq.builder()
                    .question("Do I need technical skills to use LeadsGuru?")
                    .answer("Not at all! LeadsGuru is designed for users of all skill levels. Our drag-and-drop funnel builder, pre-designed templates, and AI assistant make it easy to get started without any coding knowledge. We also offer step-by-step tutorials and 24/7 support to help you every step of the way.")
                    .category("Getting Started")
                    .tags("beginner,technical,skills,easy")
                    .displayOrder(4)
                    .active(true)
                    .build());

            faqRepository.save(Faq.builder()
                    .question("How does the AI chatbot help my business?")
                    .answer("Our AI chatbot acts as a 24/7 virtual assistant for your business. It can answer customer questions, capture leads, recommend services, book consultations, and guide visitors toward conversion - all automatically. Businesses using our chatbot see an average 35% increase in lead capture and 28% improvement in customer satisfaction.")
                    .category("Features")
                    .tags("chatbot,AI,automation,features")
                    .displayOrder(5)
                    .active(true)
                    .build());

            faqRepository.save(Faq.builder()
                    .question("What is lead generation and why do I need it?")
                    .answer("Lead generation is the process of attracting and converting strangers into prospects interested in your products or services. Without a steady flow of leads, your business cannot grow. LeadsGuru provides proven lead generation strategies, capture forms, landing pages, and automated follow-up sequences to keep your pipeline full.")
                    .category("Business Growth")
                    .tags("leads,generation,growth,pipeline")
                    .displayOrder(6)
                    .active(true)
                    .build());

            faqRepository.save(Faq.builder()
                    .question("Can I cancel my subscription anytime?")
                    .answer("Yes, you can cancel your subscription at any time with no cancellation fees. Your access will continue until the end of your current billing period. We also offer a 30-day money-back guarantee for new users, so you can try LeadsGuru completely risk-free.")
                    .category("Pricing")
                    .tags("cancel,refund,money back,subscription")
                    .displayOrder(7)
                    .active(true)
                    .build());

            faqRepository.save(Faq.builder()
                    .question("How long does it take to see results?")
                    .answer("Most users see their first leads within the first week of setting up their funnels. Significant results typically appear within 30-60 days as you optimize your campaigns. Our AI continuously learns and improves your conversions over time. We provide detailed analytics so you can track your progress in real-time.")
                    .category("Business Growth")
                    .tags("results,timeline,roi,success")
                    .displayOrder(8)
                    .active(true)
                    .build());

            faqRepository.save(Faq.builder()
                    .question("Is my data secure with LeadsGuru?")
                    .answer("Security is our top priority. We use bank-level 256-bit SSL encryption, secure data centers with 99.9% uptime, regular security audits, and full GDPR compliance. Your customer data and business information are never shared with third parties. We also offer two-factor authentication for added account security.")
                    .category("Security")
                    .tags("security,privacy,data,GDPR")
                    .displayOrder(9)
                    .active(true)
                    .build());

            faqRepository.save(Faq.builder()
                    .question("What kind of support do you offer?")
                    .answer("We offer multiple support channels: 24/7 live chat, email support with 2-hour response time, comprehensive knowledge base, video tutorials, and weekly live Q&A sessions. Pro and Elite members get priority support with dedicated account managers. Our average customer satisfaction rating for support is 4.9/5.")
                    .category("Support")
                    .tags("support,help,customer service,contact")
                    .displayOrder(10)
                    .active(true)
                    .build());

            log.info("FAQs initialized");
        }
    }
}
