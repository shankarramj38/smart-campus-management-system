
const issueForm = document.getElementById("issueForm");

// Get authentication header
const authHeader = sessionStorage.getItem("authHeader");

// Check student authentication
if (!localStorage.getItem("student") || !authHeader) {
    window.location.href = "login.html";
}

// Handle issue submission
issueForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const studentId = Number(
        document.getElementById("studentId").value
    );

    const title = document.getElementById("title").value.trim();

    const description = document.getElementById("description").value.trim();

    const reportedDate = document.getElementById("reportedDate").value;

    try {
        const response = await fetch(
            "http://localhost:8080/api/issues",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": authHeader
                },
                body: JSON.stringify({
                    student: { id: studentId },
                    title: title,
                    description: description,
                    reportedDate: reportedDate
                })
            }
        );

        // Read response safely
        const responseText = await response.text();

        let data = {};

        try {
            data = JSON.parse(responseText);
        } catch {
            data = { message: responseText };
        }

        if (response.ok) {

            alert("Issue reported successfully!");

            issueForm.reset();

        } else {

            console.error("Status:", response.status);
            console.error("Response:", data);

            alert(data.message || "Issue reporting failed!");
        }

    } catch (error) {

        console.error("Network error:", error);

        alert("Unable to reach the server. Check whether Spring Boot is running.");
    }
});
