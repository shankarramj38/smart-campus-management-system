
const loginForm = document.getElementById("loginForm");

loginForm.addEventListener("submit", async function(event) {
    event.preventDefault();

    const email = document.getElementById("email").value.trim();
    const password = document.getElementById("password").value;

    try {
        const response = await fetch("http://localhost:8080/api/students/login", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                email: email,
                password: password
            })
        });

        const data = await response.json();

        if (response.ok) {
            // Save student details
            localStorage.setItem("student", JSON.stringify(data));

            // Save Basic Auth for protected API requests
            const authHeader = "Basic " + btoa(email + ":" + password);
            sessionStorage.setItem("authHeader", authHeader);

            // Redirect to dashboard
            window.location.href = "dashboard.html";

        } else {
            alert(data.message || "Login failed!");
        }

    } catch (error) {
        alert("Unable to connect to the server. Please check whether Spring Boot is running.");
        console.error(error);
    }
});
