
const admin = JSON.parse(localStorage.getItem("admin"));
const adminAuthHeader = sessionStorage.getItem("adminAuthHeader");

// Check admin authentication
if (!admin || !adminAuthHeader) {
    window.location.href = "admin-login.html";
}

// Load dashboard statistics
async function loadDashboardStats() {

    try {

        const headers = {
            "Authorization": adminAuthHeader
        };

        // Fetch all dashboard data
        const [studentResponse, resourceResponse, bookingResponse, issueResponse] =
            await Promise.all([
                fetch("http://localhost:8080/api/students", { headers }),
                fetch("http://localhost:8080/api/resources", { headers }),
                fetch("http://localhost:8080/api/bookings", { headers }),
                fetch("http://localhost:8080/api/issues", { headers })
            ]);

        if (!studentResponse.ok) {
            throw new Error("Unable to load students: " + studentResponse.status);
        }

        if (!resourceResponse.ok) {
            throw new Error("Unable to load resources: " + resourceResponse.status);
        }

        if (!bookingResponse.ok) {
            throw new Error("Unable to load bookings: " + bookingResponse.status);
        }

        if (!issueResponse.ok) {
            throw new Error("Unable to load issues: " + issueResponse.status);
        }

        const students = await studentResponse.json();
        const resources = await resourceResponse.json();
        const bookings = await bookingResponse.json();
        const issues = await issueResponse.json();

        // Validate API responses
        if (!Array.isArray(students) ||
            !Array.isArray(resources) ||
            !Array.isArray(bookings) ||
            !Array.isArray(issues)) {
            throw new Error("Invalid API response format");
        }

        // ==============================
        // STUDENT STATISTICS
        // ==============================

        document.getElementById("totalStudents").textContent =
            students.length;


        // ==============================
        // RESOURCE STATISTICS
        // ==============================

        document.getElementById("totalResources").textContent =
            resources.length;

        const availableCount = resources.filter(
            resource => resource.available === true
        ).length;

        const unavailableCount = resources.filter(
            resource => resource.available === false
        ).length;

        document.getElementById("availableResources").textContent =
            availableCount;

        document.getElementById("unavailableResources").textContent =
            unavailableCount;


        // ==============================
        // BOOKING STATISTICS
        // ==============================

        document.getElementById("totalBookings").textContent =
            bookings.length;

        const approvedCount = bookings.filter(
            booking => booking.status === "APPROVED"
        ).length;

        const rejectedCount = bookings.filter(
            booking => booking.status === "REJECTED"
        ).length;

        document.getElementById("approvedBookings").textContent =
            approvedCount;

        document.getElementById("rejectedBookings").textContent =
            rejectedCount;


        // ==============================
        // ISSUE STATISTICS
        // ==============================

        document.getElementById("totalIssues").textContent =
            issues.length;

        const openCount = issues.filter(
            issue => issue.status === "OPEN"
        ).length;

        const inProgressCount = issues.filter(
            issue => issue.status === "IN_PROGRESS"
        ).length;

        const resolvedCount = issues.filter(
            issue => issue.status === "RESOLVED"
        ).length;

        document.getElementById("openIssues").textContent =
            openCount;

        document.getElementById("inProgressIssues").textContent =
            inProgressCount;

        document.getElementById("resolvedIssues").textContent =
            resolvedCount;


        // ==============================
        // RECENT BOOKINGS
        // ==============================

        const recentBookings = document.getElementById("recentBookings");

        const latestBookings = [...bookings]
            .sort((a, b) =>
                new Date(b.bookingDate) - new Date(a.bookingDate)
            )
            .slice(0, 5);

        recentBookings.innerHTML = "";

        if (latestBookings.length === 0) {

            recentBookings.textContent = "No bookings available.";

        } else {

            latestBookings.forEach(booking => {

                const item = document.createElement("div");
                item.className = "recent-item";

                const student = document.createElement("strong");
                student.textContent = booking.studentName;

                const resource = document.createElement("p");
                resource.textContent = "Resource: " + booking.resourceName;

                const date = document.createElement("p");
                date.textContent = "Date: " + booking.bookingDate;

                const status = document.createElement("span");
                status.className = "status-badge " + booking.status.toLowerCase();
                status.textContent = booking.status;

                item.appendChild(student);
                item.appendChild(resource);
                item.appendChild(date);
                item.appendChild(status);

                recentBookings.appendChild(item);

            });

        }


        // ==============================
        // RECENT ISSUES
        // ==============================

        const recentIssues = document.getElementById("recentIssues");

        const latestIssues = [...issues]
            .sort((a, b) =>
                new Date(b.reportedDate) - new Date(a.reportedDate)
            )
            .slice(0, 5);

        recentIssues.innerHTML = "";

        if (latestIssues.length === 0) {

            recentIssues.textContent = "No issues reported.";

        } else {

            latestIssues.forEach(issue => {

                const item = document.createElement("div");
                item.className = "recent-item";

                const title = document.createElement("strong");
                title.textContent = issue.title;

                const student = document.createElement("p");
                student.textContent = "Student: " + issue.studentName;

                const date = document.createElement("p");
                date.textContent = "Date: " + issue.reportedDate;

                const status = document.createElement("span");
                status.className = "status-badge " + issue.status.toLowerCase();
                status.textContent = issue.status.replace("_", " ");

                item.appendChild(title);
                item.appendChild(student);
                item.appendChild(date);
                item.appendChild(status);

                recentIssues.appendChild(item);

            });

        }

        console.log("Dashboard statistics loaded successfully.");

    } catch (error) {

        console.error("Dashboard statistics error:", error);

        document.getElementById("recentBookings").textContent =
            "Unable to load bookings. Check the browser console.";

        document.getElementById("recentIssues").textContent =
            "Unable to load issues. Check the browser console.";

    }

}

// Execute dashboard function
if (admin && adminAuthHeader) {
    loadDashboardStats();
}
