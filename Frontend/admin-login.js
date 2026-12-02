
document.getElementById("adminLoginForm")
    .addEventListener("submit", async function(event) {

        event.preventDefault();

        const username = document.getElementById("username").value.trim();
        const password = document.getElementById("password").value;
        const message = document.getElementById("message");

        try {
            const response = await fetch(
                "http://localhost:8080/api/admin/login",
                {
                    method: "POST",
                    headers: {
                        "Content-Type": "application/json"
                    },
                    body: JSON.stringify({
                        username: username,
                        password: password
                    })
                }
            );

            const data = await response.json();

            if (response.ok) {

                // Store admin details
                localStorage.setItem("admin", JSON.stringify(data));

                // Generate Basic Authentication header
                const authHeader = "Basic " + btoa(username + ":" + password);

                // Store authentication header for this browser session
                sessionStorage.setItem("adminAuthHeader", authHeader);

                message.textContent = "Login successful!";

                window.location.href = "admin-dashboard.html";

            } else {
                message.textContent = data.message || "Invalid username or password.";
            }

        } catch (error) {
            message.textContent = "Unable to connect to server.";
            console.error(error);
        }
    });
