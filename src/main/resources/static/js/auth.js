async function signup() {
    const data = {
        name: document.getElementById("signup-name").value.trim(),
        email: document.getElementById("signup-email").value.trim(),
        password: document.getElementById("signup-password").value.trim()
    };

    const res = await apiRequest("/auth/signup", "POST", JSON.stringify(data));

    saveToken(res.token);
    showApp();
    loadDocuments();
    showToast("Account created successfully");
}

async function login() {
    const data = {
        email: document.getElementById("login-email").value.trim(),
        password: document.getElementById("login-password").value.trim()
    };

    const res = await apiRequest("/auth/login", "POST", JSON.stringify(data));

    saveToken(res.token);
    showApp();
    loadDocuments();
    showToast("Logged in successfully");
}

function logout() {
    removeToken();
    showAuth();
    showToast("Logged out");
}