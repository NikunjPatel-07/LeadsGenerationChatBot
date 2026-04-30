// ===== LeadsGuru Admin Dashboard JavaScript =====

const API_BASE = '/api';
let currentSection = 'dashboard';

// ===== Initialize =====
document.addEventListener('DOMContentLoaded', () => {
    initSidebar();
    loadDashboardStats();
    initNavigation();
    initLogout();
});

// ===== Sidebar Navigation =====
function initSidebar() {
    document.querySelectorAll('.sidebar-link[data-section]').forEach(link => {
        link.addEventListener('click', (e) => {
            e.preventDefault();
            const section = link.getAttribute('data-section');
            showSection(section);

            // Update active state
            document.querySelectorAll('.sidebar-link').forEach(l => l.classList.remove('active'));
            link.classList.add('active');
        });
    });
}

function showSection(section) {
    currentSection = section;

    // Hide all sections
    document.querySelectorAll('[id$="Section"]').forEach(el => {
        el.classList.add('hidden');
    });

    // Show target section
    const target = document.getElementById(section + 'Section');
    if (target) {
        target.classList.remove('hidden');
    }

    // Update header title
    const titles = {
        dashboard: 'Dashboard',
        leads: 'Leads Management',
        users: 'User Management',
        faqs: 'FAQ Management',
        contacts: 'Contact Messages',
        chats: 'Chat Sessions'
    };
    document.querySelector('.admin-header h1').textContent = titles[section] || 'Dashboard';

    // Load section data
    switch(section) {
        case 'dashboard':
            loadDashboardStats();
            break;
        case 'leads':
            loadLeads();
            break;
        case 'users':
            loadUsers();
            break;
        case 'faqs':
            loadFaqs();
            break;
        case 'contacts':
            loadContacts();
            break;
        case 'chats':
            loadChatSessions();
            break;
    }
}

// ===== API Helper =====
async function api(endpoint, options = {}) {
    const token = localStorage.getItem('token');
    const defaults = {
        headers: {
            'Content-Type': 'application/json',
            ...(token && { 'Authorization': `Bearer ${token}` })
        }
    };

    const res = await fetch(API_BASE + endpoint, { ...defaults, ...options });

    if (res.status === 401) {
        localStorage.removeItem('token');
        window.location.href = '/login';
        return;
    }

    return res.json();
}

// ===== Dashboard Stats =====
async function loadDashboardStats() {
    const result = await api('/admin/dashboard');
    if (result && result.success) {
        const stats = result.data;
        document.getElementById('statUsers').textContent = stats.totalUsers || 0;
        document.getElementById('statLeads').textContent = stats.totalLeads || 0;
        document.getElementById('statSessions').textContent = stats.totalChatSessions || 0;
        document.getElementById('statMessages').textContent = stats.totalMessages || 0;
        document.getElementById('statTodayLeads').textContent = stats.newLeadsToday || 0;
        document.getElementById('statConversion').textContent = (stats.conversionRate || 0) + '%';
    }
}

// ===== Leads Management =====
async function loadLeads() {
    const result = await api('/leads');
    if (!result || !result.success) return;

    const tbody = document.querySelector('#leadsTable tbody');
    tbody.innerHTML = '';

    result.data.forEach(lead => {
        const row = document.createElement('tr');
        row.innerHTML = `
            <td><strong>${escapeHtml(lead.name)}</strong></td>
            <td>${escapeHtml(lead.email)}</td>
            <td>${escapeHtml(lead.phone || '-')}</td>
            <td><span class="status-badge status-${lead.status.toLowerCase()}">${lead.status}</span></td>
            <td>${formatDate(lead.createdAt)}</td>
            <td>
                <select class="status-select" data-id="${lead.id}" onchange="updateLeadStatus(this)">
                    <option value="NEW" ${lead.status === 'NEW' ? 'selected' : ''}>New</option>
                    <option value="CONTACTED" ${lead.status === 'CONTACTED' ? 'selected' : ''}>Contacted</option>
                    <option value="QUALIFIED" ${lead.status === 'QUALIFIED' ? 'selected' : ''}>Qualified</option>
                    <option value="CONVERTED" ${lead.status === 'CONVERTED' ? 'selected' : ''}>Converted</option>
                    <option value="LOST" ${lead.status === 'LOST' ? 'selected' : ''}>Lost</option>
                </select>
            </td>
        `;
        tbody.appendChild(row);
    });
}

async function updateLeadStatus(select) {
    const id = select.getAttribute('data-id');
    const status = select.value;

    const result = await api(`/leads/${id}/status?status=${status}`, {
        method: 'PUT'
    });

    if (result && result.success) {
        showToast('Lead status updated', 'success');
        loadLeads();
    }
}

function exportLeads() {
    api('/leads').then(result => {
        if (!result || !result.success) return;

        const csv = convertToCSV(result.data);
        downloadCSV(csv, 'leads.csv');
    });
}

// ===== Users Management =====
async function loadUsers() {
    const result = await api('/admin/users');
    if (!result || !result.success) return;

    const tbody = document.querySelector('#usersTable tbody');
    tbody.innerHTML = '';

    result.data.forEach(user => {
        const row = document.createElement('tr');
        row.innerHTML = `
            <td><strong>${escapeHtml(user.fullName)}</strong></td>
            <td>${escapeHtml(user.email)}</td>
            <td><span class="status-badge status-${user.role.toLowerCase()}">${user.role}</span></td>
            <td><span class="status-badge ${user.active ? 'status-converted' : 'status-lost'}">${user.active ? 'Active' : 'Inactive'}</span></td>
            <td>${formatDate(user.createdAt)}</td>
        `;
        tbody.appendChild(row);
    });
}

// ===== FAQ Management =====
async function loadFaqs() {
    const result = await api('/faqs');
    if (!result || !result.success) return;

    const tbody = document.querySelector('#faqsTable tbody');
    tbody.innerHTML = '';

    result.data.forEach(faq => {
        const row = document.createElement('tr');
        row.innerHTML = `
            <td><strong>${escapeHtml(faq.question.substring(0, 60))}${faq.question.length > 60 ? '...' : ''}</strong></td>
            <td>${escapeHtml(faq.category || '-')}</td>
            <td>${faq.displayOrder}</td>
            <td><span class="status-badge ${faq.active ? 'status-converted' : 'status-lost'}">${faq.active ? 'Active' : 'Inactive'}</span></td>
            <td>${faq.viewCount}</td>
            <td>
                <button class="btn btn-sm btn-primary" onclick="editFaq(${faq.id})">Edit</button>
                <button class="btn btn-sm btn-danger" onclick="deleteFaq(${faq.id})">Delete</button>
            </td>
        `;
        tbody.appendChild(row);
    });
}

function showFaqForm() {
    document.getElementById('faqModalTitle').textContent = 'Add FAQ';
    document.getElementById('faqId').value = '';
    document.getElementById('faqForm').reset();
    document.getElementById('faqModal').classList.remove('hidden');
}

function closeFaqModal() {
    document.getElementById('faqModal').classList.add('hidden');
}

async function editFaq(id) {
    const result = await api(`/faqs/${id}`);
    if (!result || !result.success) return;

    const faq = result.data;
    document.getElementById('faqModalTitle').textContent = 'Edit FAQ';
    document.getElementById('faqId').value = faq.id;
    document.getElementById('faqQuestion').value = faq.question;
    document.getElementById('faqAnswer').value = faq.answer;
    document.getElementById('faqCategory').value = faq.category || '';
    document.getElementById('faqTags').value = faq.tags || '';
    document.getElementById('faqOrder').value = faq.displayOrder;
    document.getElementById('faqActive').checked = faq.active;

    document.getElementById('faqModal').classList.remove('hidden');
}

async function deleteFaq(id) {
    if (!confirm('Are you sure you want to delete this FAQ?')) return;

    const result = await api(`/faqs/${id}`, { method: 'DELETE' });
    if (result && result.success) {
        showToast('FAQ deleted', 'success');
        loadFaqs();
    }
}

// FAQ Form Submit
document.addEventListener('DOMContentLoaded', () => {
    const faqForm = document.getElementById('faqForm');
    if (faqForm) {
        faqForm.addEventListener('submit', async (e) => {
            e.preventDefault();

            const id = document.getElementById('faqId').value;
            const data = {
                question: document.getElementById('faqQuestion').value,
                answer: document.getElementById('faqAnswer').value,
                category: document.getElementById('faqCategory').value,
                tags: document.getElementById('faqTags').value,
                displayOrder: parseInt(document.getElementById('faqOrder').value),
                active: document.getElementById('faqActive').checked
            };

            const endpoint = id ? `/faqs/${id}` : '/faqs';
            const method = id ? 'PUT' : 'POST';

            const result = await api(endpoint, {
                method: method,
                body: JSON.stringify(data)
            });

            if (result && result.success) {
                showToast(id ? 'FAQ updated' : 'FAQ created', 'success');
                closeFaqModal();
                loadFaqs();
            }
        });
    }
});

// ===== Contact Messages =====
async function loadContacts() {
    const result = await api('/admin/contacts');
    if (!result || !result.success) return;

    const tbody = document.querySelector('#contactsTable tbody');
    tbody.innerHTML = '';

    result.data.forEach(msg => {
        const row = document.createElement('tr');
        row.innerHTML = `
            <td><strong>${escapeHtml(msg.name)}</strong></td>
            <td>${escapeHtml(msg.email)}</td>
            <td>${escapeHtml(msg.subject)}</td>
            <td><span class="status-badge status-${msg.status.toLowerCase()}">${msg.status}</span></td>
            <td>${formatDate(msg.createdAt)}</td>
        `;
        tbody.appendChild(row);
    });
}

// ===== Chat Sessions =====
async function loadChatSessions() {
    const result = await api('/admin/sessions');
    if (!result || !result.success) return;

    const tbody = document.querySelector('#chatsTable tbody');
    tbody.innerHTML = '';

    result.data.forEach(session => {
        const row = document.createElement('tr');
        row.innerHTML = `
            <td><code>${session.sessionId.substring(0, 20)}...</code></td>
            <td>${session.ipAddress || '-'}</td>
            <td>${session.messages ? session.messages.length : 0}</td>
            <td><span class="status-badge ${session.active ? 'status-converted' : 'status-lost'}">${session.active ? 'Active' : 'Ended'}</span></td>
            <td>${formatDate(session.createdAt)}</td>
        `;
        tbody.appendChild(row);
    });
}

// ===== Logout =====
function initLogout() {
    const logoutBtn = document.getElementById('adminLogout');
    if (logoutBtn) {
        logoutBtn.addEventListener('click', (e) => {
            e.preventDefault();
            localStorage.removeItem('token');
            localStorage.removeItem('user');
            window.location.href = '/login';
        });
    }
}

// ===== Utilities =====
function escapeHtml(text) {
    if (!text) return '';
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

function formatDate(dateString) {
    if (!dateString) return '-';
    const date = new Date(dateString);
    return date.toLocaleDateString('en-US', {
        year: 'numeric',
        month: 'short',
        day: 'numeric',
        hour: '2-digit',
        minute: '2-digit'
    });
}

function convertToCSV(data) {
    if (!data || !data.length) return '';
    const headers = Object.keys(data[0]);
    const rows = data.map(obj => 
        headers.map(h => {
            const val = obj[h];
            if (val === null || val === undefined) return '';
            const str = String(val).replace(/"/g, '""');
            return str.includes(',') || str.includes('"') || str.includes('\n') ? `"${str}"` : str;
        }).join(',')
    );
    return [headers.join(','), ...rows].join('\n');
}

function downloadCSV(csv, filename) {
    const blob = new Blob([csv], { type: 'text/csv' });
    const url = window.URL.createObjectURL(blob);
    const a = document.createElement('a');
    a.href = url;
    a.download = filename;
    document.body.appendChild(a);
    a.click();
    document.body.removeChild(a);
    window.URL.revokeObjectURL(url);
}

function showToast(message, type = 'info') {
    const toast = document.createElement('div');
    toast.textContent = message;
    toast.style.cssText = `
        position: fixed;
        top: 20px;
        right: 20px;
        padding: 1rem 1.5rem;
        background: ${type === 'success' ? '#10b981' : type === 'error' ? '#ef4444' : '#6366f1'};
        color: white;
        border-radius: 8px;
        font-weight: 600;
        z-index: 10000;
        animation: slideIn 0.3s ease;
    `;
    document.body.appendChild(toast);
    setTimeout(() => {
        toast.style.animation = 'slideOut 0.3s ease';
        setTimeout(() => toast.remove(), 300);
    }, 3000);
}

// Add animation styles
const style = document.createElement('style');
style.textContent = `
    @keyframes slideIn {
        from { transform: translateX(100%); opacity: 0; }
        to { transform: translateX(0); opacity: 1; }
    }
    @keyframes slideOut {
        from { transform: translateX(0); opacity: 1; }
        to { transform: translateX(100%); opacity: 0; }
    }
    .status-select {
        padding: 0.35rem 0.5rem;
        border: 1px solid var(--admin-border);
        border-radius: 6px;
        font-family: inherit;
        font-size: 0.85rem;
        background: var(--admin-card);
        cursor: pointer;
    }
`;
document.head.appendChild(style);

// ===== Navigation guard =====
function initNavigation() {
    const token = localStorage.getItem('token');
    if (!token && !window.location.pathname.includes('/login')) {
        // Optionally redirect to login
    }
}
