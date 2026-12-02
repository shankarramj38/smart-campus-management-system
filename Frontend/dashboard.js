
console.log("Student Dashboard loaded!");

// Get saved student details
const studentData = localStorage.getItem("student");
const authHeader = sessionStorage.getItem("authHeader");

// Check student authentication
if (!studentData || !authHeader) {

    window.location.href = "login.html";

} else {

    const student = JSON.parse(studentData);

    // Display student name
    document.getElementById("welcomeMessage").textContent =
        "Welcome, " + student.fullName + "!";

    document.getElementById("profileName").textContent =
        student.fullName;

    // Display student email
    document.getElementById("studentEmail").textContent =
        student.email;

    // Handle logout
    const logoutBtn = document.getElementById("logoutBtn");

    logoutBtn.addEventListener("click", function() {

        localStorage.removeItem("student");
        sessionStorage.removeItem("authHeader");

        window.location.href = "login.html";
    });

    // Authorization header
    const headers = {
        "Authorization": authHeader
    };

    // Load booking statistics
    async function loadBookingStats() {

        try {

            const response = await fetch(
                "http://localhost:8080/api/bookings/my-bookings",
                { headers: headers }
            );

            if (!response.ok) {
                throw new Error("Failed to fetch bookings");
            }

            const bookings = await response.json();

            document.getElementById("totalBookings").textContent =
                bookings.length;

            const pending = bookings.filter(
                booking => booking.status === "PENDING"
            ).length;

            document.getElementById("pendingBookings").textContent =
                pending;

        } catch (error) {

            console.error("Booking statistics error:", error);
        }
    }

    // Load issue statistics
    async function loadIssueStats() {

        try {

            const response = await fetch(
                "http://localhost:8080/api/issues/my-issues",
                { headers: headers }
            );

            if (!response.ok) {
                throw new Error("Failed to fetch issues");
            }

            const issues = await response.json();

            document.getElementById("totalIssues").textContent =
                issues.length;

            const resolved = issues.filter(
                issue => issue.status === "RESOLVED"
            ).length;

            document.getElementById("resolvedIssues").textContent =
                resolved;

        } catch (error) {

            console.error("Issue statistics error:", error);
        }
    }

    // Load dashboard data
    loadBookingStats();
    loadIssueStats();
}
