const API_BASE = "";

async function apiRequest(url, method, body = null, isForm = false) {

    const headers = {};

    if (!isForm) {
        headers["Content-Type"] = "application/json";
    }

    const token = getToken();
    if (token) {
        headers["Authorization"] = "Bearer " + token;
    }

    const response = await fetch(API_BASE + url, {
        method,
        headers,
        body
    });

    if (!response.ok) {
        if (response.status === 401) {
            removeToken();
            showAuth();
        }

        let errorMsg = "Server error";
        try {
            const err = await response.json();
            errorMsg = err.error || errorMsg;
        } catch {}

        showToast(errorMsg);
        throw new Error(errorMsg);
    }

    if (response.status === 204) return null;

    return response.json();
}