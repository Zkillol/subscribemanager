function saveToken(token) {
    localStorage.setItem("jwt_token", token);
}

function getToken() {
    return localStorage.getItem("jwt_token");
}

function clearToken() {
    localStorage.removeItem("jwt_token");
    localStorage.removeItem("current_user");
}

function saveCurrentUser(user) {
    localStorage.setItem("current_user", JSON.stringify(user));
}

function getCurrentUser() {
    const user = localStorage.getItem("current_user");
    return user ? JSON.parse(user) : null;
}

function getCurrentRole() {
    const user = getCurrentUser();
    return user ? user.role : null;
}

function authHeaders(isJson = true) {
    const token = getToken();
    const headers = {};

    if (isJson) {
        headers["Content-Type"] = "application/json";
    }

    if (token) {
        headers["Authorization"] = "Bearer " + token;
    }

    return headers;
}

function requireAuth() {
    const token = getToken();
    if (!token) {
        window.location.href = "/login";
    }
}

function logout() {
    clearToken();
    window.location.href = "/login";
}

async function handleJsonResponse(response) {
    const text = await response.text();
    const data = text ? JSON.parse(text) : null;

    if (!response.ok) {
        throw new Error(data?.message || "Request failed");
    }

    return data;
}

async function loadCurrentUser() {
    const response = await fetch("/api/auth/me", {
        headers: authHeaders(false)
    });

    const data = await handleJsonResponse(response);
    saveCurrentUser(data);
    return data;
}