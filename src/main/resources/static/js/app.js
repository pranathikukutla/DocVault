async function upload() {

    const fileInput = document.getElementById("fileInput");
    const file = fileInput.files[0];

    if (!file) {
        showToast("Please select a file");
        return;
    }

    const formData = new FormData();
    formData.append("file", file);

    await apiRequest("/user/upload", "POST", formData, true);

    fileInput.value = "";
    showToast("Uploaded successfully");
    loadDocuments();
}

async function loadDocuments() {

    const container = document.getElementById("documents");
    container.innerHTML = "Loading...";

    const docs = await apiRequest("/user/documents", "GET");

    container.innerHTML = "";

    if (!docs || docs.length === 0) {
        container.innerHTML = "<p>No documents yet</p>";
        return;
    }

    docs.forEach(doc => {
        const div = document.createElement("div");
        div.className = "doc-card";

        div.innerHTML = `
            <strong>${doc.fileName}</strong>
            <p style="color: var(--muted); margin-top: 8px;">
                ${doc.summary}
            </p>
        `;

        container.appendChild(div);
    });
}

window.onload = () => {
    if (getToken()) {
        showApp();
        loadDocuments();
    } else {
        showAuth();
    }
};