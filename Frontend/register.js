
const registerForm = document.getElementById("registerForm");

registerForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    // Get registration form values
    const fullName = document.getElementById("fullName").value;
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;
    const department = document.getElementById("department").value;
    const studyYear = Number(document.getElementById("studyYear").value);

    try {
        // Send student details to Spring Boot
        const response = await fetch("http://localhost:8080/api/students/register", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({
                fullName: fullName,
                email: email,
                password: password,
                department: department,
                studyYear: studyYear
            })
        });

        const data = await response.json();

        if (response.ok) {
            alert("Registration successful!");
            window.location.href = "login.html";
        } else {
            alert(data.message || "Registration failed!");
        }

    } catch (error) {
        alert("Unable to connect to the server.");
        console.error(error);
    }
});
