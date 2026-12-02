
const adminAuthHeader = sessionStorage.getItem("adminAuthHeader");

// Check admin authentication
if (!localStorage.getItem("admin") || !adminAuthHeader) {
    window.location.href = "admin-login.html";
}

document.addEventListener("DOMContentLoaded", loadIssues);

async function loadIssues() {

    const tableBody = document.getElementById("issueTableBody");

    try {
        const response = await fetch(
            "http://localhost:8080/api/issues",
            {
                headers: {
                    "Authorization": adminAuthHeader
                }
            }
        );

        if (!response.ok) {
            throw new Error("Failed to load issues");
        }

        const issues = await response.json();

        tableBody.innerHTML = "";

        if (issues.length === 0) {
            tableBody.innerHTML =
                "<tr><td colspan='7'>No issues found</td></tr>";
            return;
        }

        issues.forEach(issue => {

            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${issue.issueId}</td>
                <td>${issue.studentName}</td>
                <td>${issue.title}</td>
                <td>${issue.description}</td>
                <td>${issue.reportedDate}</td>
                <td>${issue.status}</td>
                <td>
                    ${issue.status !== "RESOLVED" ? `
                        <button onclick="updateIssueStatus(${issue.issueId}, 'IN_PROGRESS')">
                            In Progress
                        </button>

                        <button onclick="updateIssueStatus(${issue.issueId}, 'RESOLVED')">
                            Resolve
                        </button>
                    ` : "Completed"}
                </td>
            `;

            tableBody.appendChild(row);
        });

    } catch (error) {
        console.error(error);

        tableBody.innerHTML =
            "<tr><td colspan='7'>Unable to load issues</td></tr>";
    }
}


async function updateIssueStatus(issueId, status) {

    try {
        const response = await fetch(
            `http://localhost:8080/api/issues/${issueId}/status?status=${status}`,
            {
                method: "PUT",
                headers: {
                    "Authorization": adminAuthHeader
                }
            }
        );

        if (!response.ok) {
            const errorText = await response.text();

            console.log("Status Code:", response.status);
            console.log("Error Response:", errorText);

            alert("Error " + response.status + ": " + errorText);
            return;
        }

        alert("Issue status updated successfully!");

        loadIssues();

    } catch (error) {
        console.error(error);
        alert("Unable to update issue status.");
    }
}
