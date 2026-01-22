function sendMessage() {
    const input = document.getElementById("userInput");
    const messages = document.getElementById("messages");

    if (!input || !messages) {
        console.error("HTML element missing");
        return;
    }

    const msg = input.value.trim();
    if (msg === "") return;

    // Display user message
    addMessage(msg, "user");

    // Show loading indicator
    const loadingDiv = document.createElement("div");
    loadingDiv.className = "message ai";
    loadingDiv.innerHTML = '<div class="message-content">⏳ Processing...</div>';
    messages.appendChild(loadingDiv);
    messages.scrollTop = messages.scrollHeight;

    // Send to backend API
    fetch("http://localhost:8080/chat", {
        method: "POST",
        headers: { 
            "Content-Type": "application/json",
            "Accept": "text/plain"
        },
        body: JSON.stringify(msg)
    })
    .then(res => {
        if (!res.ok) throw new Error("Network response was not ok");
        return res.text();
    })
    .then(data => {
        // Remove loading indicator
        messages.removeChild(loadingDiv);
        
        // Add AI response
        addMessage(data, "ai");
    })
    .catch(err => {
        console.error("Error:", err);
        messages.removeChild(loadingDiv);
        addMessage("Sorry, there was an error connecting to the server. Please try again.", "ai");
    });

    input.value = "";
    input.focus();
}

function addMessage(text, sender) {
    const messages = document.getElementById("messages");
    const messageDiv = document.createElement("div");
    messageDiv.className = `message ${sender}`;
    messageDiv.innerHTML = `<div class="message-content">${escapeHtml(text)}</div>`;
    messages.appendChild(messageDiv);
    messages.scrollTop = messages.scrollHeight;
}

function escapeHtml(text) {
    const div = document.createElement("div");
    div.textContent = text;
    return div.innerHTML;
}

// Allow sending message with Enter key
document.addEventListener("DOMContentLoaded", function() {
    const input = document.getElementById("userInput");
    if (input) {
        input.addEventListener("keypress", function(event) {
            if (event.key === "Enter") {
                sendMessage();
            }
        });
    }
});
