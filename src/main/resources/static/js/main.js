// ===== LeadsGuru Main JavaScript =====

document.addEventListener('DOMContentLoaded', function() {
    initTheme();
    initNavigation();
    initChatbot();
    initFAQ();
    initForms();
    initPricingToggle();
    initScrollAnimations();
});

// ===== Theme Toggle =====
function initTheme() {
    const themeToggle = document.getElementById('themeToggle');
    const themeIcon = themeToggle.querySelector('.theme-icon');
    const savedTheme = localStorage.getItem('theme') || 'light';

    document.documentElement.setAttribute('data-theme', savedTheme);
    updateThemeIcon(savedTheme);

    themeToggle.addEventListener('click', () => {
        const currentTheme = document.documentElement.getAttribute('data-theme');
        const newTheme = currentTheme === 'light' ? 'dark' : 'light';
        document.documentElement.setAttribute('data-theme', newTheme);
        localStorage.setItem('theme', newTheme);
        updateThemeIcon(newTheme);
    });
}

function updateThemeIcon(theme) {
    const themeIcon = document.querySelector('.theme-icon');
    if (themeIcon) {
        themeIcon.textContent = theme === 'light' ? '🌙' : '☀️';
    }
}

// ===== Navigation =====
function initNavigation() {
    const navToggle = document.getElementById('navToggle');
    const navMenu = document.getElementById('navMenu');
    const navbar = document.getElementById('navbar');

    if (navToggle) {
        navToggle.addEventListener('click', () => {
            navMenu.classList.toggle('active');
            navToggle.classList.toggle('active');
        });
    }

    // Navbar scroll effect
    window.addEventListener('scroll', () => {
        if (window.scrollY > 50) {
            navbar.style.boxShadow = '0 2px 20px rgba(0,0,0,0.08)';
        } else {
            navbar.style.boxShadow = 'none';
        }
    });

    // Active nav link
    const currentPath = window.location.pathname;
    document.querySelectorAll('.nav-link').forEach(link => {
        if (link.getAttribute('href') === currentPath) {
            link.classList.add('active');
        } else {
            link.classList.remove('active');
        }
    });
}

// ===== Chatbot =====
function initChatbot() {
    const chatbotToggle = document.getElementById('chatbotToggle');
    const chatbotPanel = document.getElementById('chatbotPanel');
    const chatbotClose = document.getElementById('chatbotClose');
    const chatbotInput = document.getElementById('chatbotInput');
    const chatbotSend = document.getElementById('chatbotSend');
    const chatbotMessages = document.getElementById('chatbotMessages');
    const chatbotSuggestions = document.getElementById('chatbotSuggestions');

    let sessionId = localStorage.getItem('chatSessionId') || null;
    let isTyping = false;

    function toggleChat() {
        chatbotPanel.classList.toggle('active');
        if (chatbotPanel.classList.contains('active')) {
            chatbotInput.focus();
        }
    }

    if (chatbotToggle) chatbotToggle.addEventListener('click', toggleChat);
    if (chatbotClose) chatbotClose.addEventListener('click', toggleChat);

    // Suggestion chips
    document.querySelectorAll('.suggestion-chip').forEach(chip => {
        chip.addEventListener('click', () => {
            const message = chip.getAttribute('data-msg');
            sendMessage(message);
        });
    });

    // Send message
    function sendMessage(message) {
        if (!message.trim() || isTyping) return;

        // Add user message
        addMessage(message, 'user');
        chatbotInput.value = '';

        // Show typing indicator
        showTyping();
        isTyping = true;

        // Call API
        fetch('/api/chat/message', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify({
                message: message,
                sessionId: sessionId
            })
        })
        .then(res => res.json())
        .then(data => {
            hideTyping();
            isTyping = false;

            if (data.success && data.data) {
                sessionId = data.data.sessionId;
                localStorage.setItem('chatSessionId', sessionId);

                // Add bot response with typing effect
                typeMessage(data.data.message, data.data.suggestedActions);
            }
        })
        .catch(err => {
            hideTyping();
            isTyping = false;
            addMessage('Sorry, I'm having trouble connecting. Please try again later.', 'bot');
        });
    }

    function addMessage(text, type) {
        const messageDiv = document.createElement('div');
        messageDiv.className = `chatbot-message ${type}`;

        const avatar = type === 'bot' ? '🤖' : '👤';
        const time = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });

        messageDiv.innerHTML = `
            <div class="message-avatar">${avatar}</div>
            <div class="message-content">
                <p>${escapeHtml(text)}</p>
                <div class="message-time">${time}</div>
            </div>
        `;

        chatbotMessages.appendChild(messageDiv);
        scrollToBottom();
    }

    function typeMessage(text, suggestions) {
        const messageDiv = document.createElement('div');
        messageDiv.className = 'chatbot-message bot';

        const time = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });

        messageDiv.innerHTML = `
            <div class="message-avatar">🤖</div>
            <div class="message-content">
                <p class="typing-text"></p>
                <div class="message-time">${time}</div>
            </div>
        `;

        chatbotMessages.appendChild(messageDiv);
        scrollToBottom();

        const typingText = messageDiv.querySelector('.typing-text');
        let index = 0;

        function typeChar() {
            if (index < text.length) {
                typingText.textContent += text.charAt(index);
                index++;
                scrollToBottom();
                setTimeout(typeChar, 15 + Math.random() * 20);
            } else {
                // Update suggestions
                if (suggestions && suggestions.length > 0) {
                    updateSuggestions(suggestions);
                }
            }
        }

        typeChar();
    }

    function showTyping() {
        const typingDiv = document.createElement('div');
        typingDiv.className = 'chatbot-message bot typing-indicator';
        typingDiv.id = 'typingIndicator';
        typingDiv.innerHTML = `
            <div class="message-avatar">🤖</div>
            <div class="message-content">
                <p><span class="typing-dot">.</span><span class="typing-dot">.</span><span class="typing-dot">.</span></p>
            </div>
        `;
        chatbotMessages.appendChild(typingDiv);
        scrollToBottom();
    }

    function hideTyping() {
        const indicator = document.getElementById('typingIndicator');
        if (indicator) indicator.remove();
    }

    function updateSuggestions(suggestions) {
        chatbotSuggestions.innerHTML = '';
        suggestions.forEach(suggestion => {
            const chip = document.createElement('button');
            chip.className = 'suggestion-chip';
            chip.textContent = suggestion;
            chip.addEventListener('click', () => sendMessage(suggestion));
            chatbotSuggestions.appendChild(chip);
        });
    }

    function scrollToBottom() {
        chatbotMessages.scrollTop = chatbotMessages.scrollHeight;
    }

    function escapeHtml(text) {
        const div = document.createElement('div');
        div.textContent = text;
        return div.innerHTML;
    }

    // Event listeners
    if (chatbotSend) {
        chatbotSend.addEventListener('click', () => sendMessage(chatbotInput.value));
    }

    if (chatbotInput) {
        chatbotInput.addEventListener('keypress', (e) => {
            if (e.key === 'Enter') sendMessage(chatbotInput.value);
        });
    }
}

// ===== FAQ Accordion =====
function initFAQ() {
    // FAQ toggle is handled inline with onclick
}

function toggleFaq(button) {
    const item = button.parentElement;
    const isActive = item.classList.contains('active');

    // Close all in same accordion
    const accordion = item.closest('.faq-accordion');
    if (accordion) {
        accordion.querySelectorAll('.faq-item').forEach(i => i.classList.remove('active'));
    }

    // Toggle current
    if (!isActive) {
        item.classList.add('active');
    }
}

function filterFaq(category) {
    const items = document.querySelectorAll('.faq-page-accordion .faq-item');
    const buttons = document.querySelectorAll('.faq-cat-btn');

    buttons.forEach(btn => {
        btn.classList.remove('active');
        if (btn.textContent === category || (category === 'all' && btn.textContent === 'All')) {
            btn.classList.add('active');
        }
    });

    items.forEach(item => {
        if (category === 'all' || item.getAttribute('data-category') === category) {
            item.style.display = '';
        } else {
            item.style.display = 'none';
        }
    });
}

// ===== Forms =====
function initForms() {
    // Contact form
    const contactForm = document.getElementById('contactForm');
    if (contactForm) {
        contactForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const formData = new FormData(contactForm);
            const data = Object.fromEntries(formData);

            try {
                const res = await fetch('/api/public/contact', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(data)
                });

                if (res.ok) {
                    showToast('Message sent successfully! We'll get back to you soon.', 'success');
                    contactForm.reset();
                } else {
                    showToast('Failed to send message. Please try again.', 'error');
                }
            } catch (err) {
                showToast('Network error. Please try again.', 'error');
            }
        });
    }

    // Login form
    const loginForm = document.getElementById('loginForm');
    if (loginForm) {
        loginForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const formData = new FormData(loginForm);
            const data = Object.fromEntries(formData);

            try {
                const res = await fetch('/api/auth/login', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(data)
                });

                const result = await res.json();
                if (result.success) {
                    localStorage.setItem('token', result.data.token);
                    localStorage.setItem('user', JSON.stringify(result.data.user));
                    showToast('Login successful! Redirecting...', 'success');
                    setTimeout(() => {
                        window.location.href = '/admin/dashboard';
                    }, 1000);
                } else {
                    showToast(result.message || 'Login failed', 'error');
                }
            } catch (err) {
                showToast('Network error. Please try again.', 'error');
            }
        });
    }

    // Register form
    const registerForm = document.getElementById('registerForm');
    if (registerForm) {
        registerForm.addEventListener('submit', async (e) => {
            e.preventDefault();
            const formData = new FormData(registerForm);
            const data = Object.fromEntries(formData);

            try {
                const res = await fetch('/api/auth/register', {
                    method: 'POST',
                    headers: { 'Content-Type': 'application/json' },
                    body: JSON.stringify(data)
                });

                const result = await res.json();
                if (result.success) {
                    localStorage.setItem('token', result.data.token);
                    localStorage.setItem('user', JSON.stringify(result.data.user));
                    showToast('Account created! Welcome to LeadsGuru.', 'success');
                    setTimeout(() => {
                        window.location.href = '/';
                    }, 1500);
                } else {
                    showToast(result.message || 'Registration failed', 'error');
                }
            } catch (err) {
                showToast('Network error. Please try again.', 'error');
            }
        });
    }
}

// ===== Pricing Toggle =====
function initPricingToggle() {
    const billingToggle = document.getElementById('billingToggle');
    if (!billingToggle) return;

    billingToggle.addEventListener('change', () => {
        const isAnnual = billingToggle.checked;
        document.querySelectorAll('.pricing-price .amount').forEach(el => {
            const monthlyPrice = parseFloat(el.textContent);
            const annualPrice = (monthlyPrice * 0.8).toFixed(0);
            el.textContent = isAnnual ? annualPrice : monthlyPrice;
        });
    });
}

// ===== Scroll Animations =====
function initScrollAnimations() {
    const observer = new IntersectionObserver((entries) => {
        entries.forEach(entry => {
            if (entry.isIntersecting) {
                entry.target.classList.add('animate-in');
            }
        });
    }, { threshold: 0.1 });

    document.querySelectorAll('.feature-card, .step-card, .testimonial-card, .pricing-card').forEach(el => {
        el.style.opacity = '0';
        el.style.transform = 'translateY(30px)';
        el.style.transition = 'opacity 0.6s ease, transform 0.6s ease';
        observer.observe(el);
    });
}

// Add animate-in class styles dynamically
const style = document.createElement('style');
style.textContent = `
    .animate-in {
        opacity: 1 !important;
        transform: translateY(0) !important;
    }
    .typing-indicator .typing-dot {
        animation: typingBounce 1.4s infinite ease-in-out both;
        display: inline-block;
    }
    .typing-indicator .typing-dot:nth-child(1) { animation-delay: -0.32s; }
    .typing-indicator .typing-dot:nth-child(2) { animation-delay: -0.16s; }
    @keyframes typingBounce {
        0%, 80%, 100% { transform: scale(0); }
        40% { transform: scale(1); }
    }
`;
document.head.appendChild(style);

// ===== Toast Notifications =====
function showToast(message, type = 'info') {
    const toast = document.createElement('div');
    toast.className = `toast toast-${type}`;
    toast.textContent = message;

    const colors = {
        success: '#10b981',
        error: '#ef4444',
        warning: '#f59e0b',
        info: '#6366f1'
    };

    toast.style.cssText = `
        position: fixed;
        top: 90px;
        right: 20px;
        padding: 1rem 1.5rem;
        background: ${colors[type] || colors.info};
        color: white;
        border-radius: 12px;
        font-weight: 600;
        font-size: 0.9rem;
        box-shadow: 0 10px 40px rgba(0,0,0,0.15);
        z-index: 10000;
        animation: slideInRight 0.3s ease;
    `;

    document.body.appendChild(toast);

    setTimeout(() => {
        toast.style.animation = 'slideOutRight 0.3s ease';
        setTimeout(() => toast.remove(), 300);
    }, 4000);
}

const toastStyle = document.createElement('style');
toastStyle.textContent = `
    @keyframes slideInRight {
        from { transform: translateX(100%); opacity: 0; }
        to { transform: translateX(0); opacity: 1; }
    }
    @keyframes slideOutRight {
        from { transform: translateX(0); opacity: 1; }
        to { transform: translateX(100%); opacity: 0; }
    }
`;
document.head.appendChild(toastStyle);

// ===== Lead Capture from Chatbot =====
function showLeadCapture() {
    const modal = document.createElement('div');
    modal.className = 'lead-capture-modal';
    modal.innerHTML = `
        <div class="lead-capture-content">
            <h3>Get Your Free Business Growth Guide</h3>
            <p>Enter your details and we'll send you our proven 7-step framework for generating leads on autopilot.</p>
            <form id="leadCaptureForm">
                <input type="text" name="name" placeholder="Your Name" required>
                <input type="email" name="email" placeholder="Your Email" required>
                <input type="tel" name="phone" placeholder="Phone (optional)">
                <button type="submit" class="btn btn-primary">Send Me The Guide</button>
            </form>
            <button class="lead-capture-close" onclick="this.closest('.lead-capture-modal').remove()">✕</button>
        </div>
    `;

    modal.style.cssText = `
        position: fixed;
        top: 0; left: 0; right: 0; bottom: 0;
        background: rgba(0,0,0,0.5);
        display: flex;
        align-items: center;
        justify-content: center;
        z-index: 10000;
        padding: 1rem;
    `;

    document.body.appendChild(modal);

    modal.querySelector('#leadCaptureForm').addEventListener('submit', async (e) => {
        e.preventDefault();
        const formData = new FormData(e.target);
        const data = Object.fromEntries(formData);
        data.source = 'chatbot_modal';

        try {
            const res = await fetch('/api/leads/capture', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify(data)
            });

            if (res.ok) {
                showToast('Thanks! Check your email for the guide.', 'success');
                modal.remove();
            }
        } catch (err) {
            showToast('Something went wrong. Please try again.', 'error');
        }
    });
}
