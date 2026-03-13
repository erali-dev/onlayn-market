// API sozlamalari
const api = axios.create({
    baseURL: 'http://localhost:8080/api',
    headers: { 'Content-Type': 'application/json' }
});

// Har bir so'rovga token qo'shish
api.interceptors.request.use(config => {
    const token = localStorage.getItem("token");
    if (token) config.headers.Authorization = `Bearer ${token}`;
    return config;
});

// Bildirishnomalar uchun yordamchi funksiya
const notify = (msg, icon = "success") => {
    Swal.fire({ text: msg, icon: icon, toast: true, position: 'top-end', showConfirmButton: false, timer: 2000 });
};

// --- PAROL KO'ZCHASI (TOGGLE) ---
window.togglePassword = (id) => {
    const input = document.getElementById(id);
    const icon = document.getElementById(id + 'Icon');
    if (input.type === "password") {
        input.type = "text";
        icon.classList.replace("fa-eye", "fa-eye-slash");
    } else {
        input.type = "password";
        icon.classList.replace("fa-eye-slash", "fa-eye");
    }
};

// JWT tokendan foydalanuvchi ma'lumotlarini ajratib olish
function parseJwt(token) {
    try {
        return JSON.parse(window.atob(token.split('.')[1].replace(/-/g, '+').replace(/_/g, '/')));
    } catch (e) {
        return {};
    }
}

// Barcha bo'limlarni yashirish
function hideAll() {
    ["authCard", "userSection", "adminSection"].forEach(id => {
        const el = document.getElementById(id);
        if (el) el.classList.add("d-none");
    });
}

// --- AUTH MANTIQI ---
window.toggleAuth = (isReg) => {
    document.getElementById("loginForm").classList.toggle("d-none", isReg);
    document.getElementById("registerForm").classList.toggle("d-none", !isReg);
};

window.handleLogin = async () => {
    const phone = document.getElementById("loginPhone").value;
    const password = document.getElementById("loginPass").value;
    if(!phone || !password) return notify("Ma'lumotlarni to'ldiring!", "warning");

    try {
        const res = await api.post("/auth/login", { phone, password });
        localStorage.setItem("token", res.data); // Serverdan kelgan tokenni saqlash
        notify("Xush kelibsiz!");
        checkAuth();
    } catch (e) {
        notify("Telefon yoki parol xato!", "error");
    }
};

window.handleRegister = async () => {
    const data = {
        fullName: document.getElementById("regName").value,
        email: document.getElementById("regEmail").value, // EMAIL QO'SHILDI
        phone: document.getElementById("regPhone").value,
        password: document.getElementById("regPass").value
    };

    // Tekshiruv
    if(!data.fullName || !data.email || !data.phone || !data.password) {
        return notify("Barcha maydonlarni, jumladan emailni ham to'ldiring!", "warning");
    }

    try {
        await api.post("/auth/register", data);
        notify("Muvaffaqiyatli ro'yxatdan o'tdingiz!");
        toggleAuth(false); // Login qismiga o'tish
    } catch (e) {
        notify("Ro'yxatdan o'tishda xatolik! Balki bu email banddir.", "error");
    }
};
window.handleLogout = () => {
    localStorage.clear();
    location.reload();
};

window.checkAuth = () => {
    const token = localStorage.getItem("token");
    if (!token) {
        hideAll();
        document.getElementById("authCard").classList.remove("d-none");
        document.getElementById("authorizedHeader").classList.add("d-none");
        return;
    }

    document.getElementById("authorizedHeader").classList.remove("d-none");
    const user = parseJwt(token);
    const isAdmin = user.role && (user.role.includes("ADMIN") || user.role.includes("ROLE_ADMIN"));

    document.getElementById("adminBtn").classList.toggle("d-none", !isAdmin);
    isAdmin ? showAdminPanel() : showHome();
};

// --- ADMIN VA TAHRIRLASH MANTIQI ---
let currentEditId = null;

window.showAdminPanel = () => {
    hideAll();
    document.getElementById("adminSection").classList.remove("d-none");
    loadStats();
    loadAdminProducts();
};

async function loadStats() {
    try {
        const res = await api.get("/auth/order/stats", { params: { days: 30 } });
        const s = res.data;
        document.getElementById("adminStatsContainer").innerHTML = `
            <div class="row g-3 mb-4 text-white">
                <div class="col-md-6">
                    <div class="card p-4 bg-primary stats-card shadow">
                        <h6 class="text-uppercase small">Jami Buyurtmalar</h6>
                        <h3 class="fw-bold">${s.totalOrders || 0} ta</h3>
                    </div>
                </div>
                <div class="col-md-6">
                    <div class="card p-4 bg-success stats-card shadow">
                        <h6 class="text-uppercase small">Umumiy Tushum</h6>
                        <h3 class="fw-bold">${(s.totalAmount || 0).toLocaleString()} UZS</h3>
                    </div>
                </div>
            </div>`;
    } catch (e) { console.error("Statistika xatosi:", e); }
}

async function loadAdminProducts() {
    try {
        const res = await api.get("/product/filter", { params: { size: 100 } });
        document.getElementById("adminProductTable").innerHTML = res.data.content.map(p => `
            <tr>
                <td class="ps-4"><img src="${p.image}" width="50" height="50" class="shadow-sm border"></td>
                <td class="fw-bold">${p.name}</td>
                <td><span class="badge bg-light text-dark border">${p.price.toLocaleString()} UZS</span></td>
                <td><span class="fw-bold">${p.stockQuantity}</span></td>
                <td class="text-center">
                    <button onclick='editProductRequest(${JSON.stringify(p)})' class="btn btn-sm btn-info text-white me-1"><i class="fa fa-edit"></i></button>
                    <button onclick="deleteProduct(${p.id})" class="btn btn-sm btn-danger"><i class="fa fa-trash"></i></button>
                </td>
            </tr>`).join("");
    } catch (e) { console.error("Mahsulot yuklash xatosi:", e); }
}

window.editProductRequest = (p) => {
    currentEditId = p.id;
    document.getElementById("prodName").value = p.name;
    document.getElementById("prodDesc").value = p.description || "";
    document.getElementById("prodPrice").value = p.price;
    document.getElementById("prodStock").value = p.stockQuantity;
    document.getElementById("prodCategory").value = p.category;
    document.getElementById("prodImage").value = p.image;

    document.getElementById("saveBtn").innerText = "Yangilash";
    document.getElementById("cancelBtn").classList.remove("d-none");
    window.scrollTo({ top: 100, behavior: 'smooth' });
};

window.saveProduct = async () => {
    const data = {
        name: document.getElementById("prodName").value,
        description: document.getElementById("prodDesc").value,
        price: Number(document.getElementById("prodPrice").value),
        stockQuantity: Number(document.getElementById("prodStock").value),
        category: document.getElementById("prodCategory").value,
        image: document.getElementById("prodImage").value
    };

    if(!data.name || !data.description || !data.price) return notify("Majburiy maydonlarni to'ldiring!", "warning");

    try {
        if (currentEditId) {
            await api.put("/product/" + currentEditId, data);
            notify("Mahsulot yangilandi!");
        } else {
            await api.post("/product", data);
            notify("Yangi mahsulot qo'shildi!");
        }
        resetProductForm();
        loadAdminProducts();
    } catch (e) {
        notify("Saqlashda xatolik!", "error");
    }
};

function resetProductForm() {
    currentEditId = null;
    document.querySelectorAll("#adminSection input").forEach(i => i.value = "");
    document.getElementById("saveBtn").innerText = "Saqlash";
    document.getElementById("cancelBtn").classList.add("d-none");
}

window.deleteProduct = async (id) => {
    const res = await Swal.fire({
        title: "Ishonchingiz komilmi?",
        text: "Mahsulot butunlay o'chiriladi!",
        icon: "warning",
        showCancelButton: true,
        confirmButtonText: "Ha, o'chirilsin!",
        cancelButtonText: "Bekor qilish"
    });

    if (res.isConfirmed) {
        try {
            await api.delete("/product/" + id);
            notify("O'chirildi");
            loadAdminProducts();
        } catch (e) { notify("O'chirishda xatolik!", "error"); }
    }
};

// --- USER (HOME) MANTIQI ---
window.showHome = () => {
    hideAll();
    document.getElementById("userSection").classList.remove("d-none");
    getProducts();
};

async function getProducts() {
    try {
        const res = await api.get("/product/filter", { params: { size: 20 } });
        document.getElementById("productGrid").innerHTML = res.data.content.map(p => `
            <div class="col-md-3">
                <div class="card product-card p-2 shadow">
                    <img src="${p.image}" class="product-img">
                    <div class="card-body text-center">
                        <h6 class="fw-bold text-dark text-truncate">${p.name}</h6>
                        <p class="price-text m-0">${p.price.toLocaleString()} UZS</p>
                    </div>
                </div>
            </div>`).join("");
    } catch (e) { console.error("Katalog xatosi:", e); }
}

// Sahifa yuklanganda authni tekshirish
document.addEventListener("DOMContentLoaded", checkAuth);