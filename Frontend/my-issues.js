
// Get logged-in student details
const student = JSON.parse(localStorage.getItem("student"));

// Get issue list container
const issueList = document.getElementById("issueList");

// Get authentication header
const authHeader = sessionStorage.getItem("authHeader");

// Check login
if (!student || !authHeader) {
    window.location.href = "login.html";
} else {

    // Fetch only logged-in student's issues
    fetch("http://localhost:8080/api/issues/my-issues", {
        headers: {
            "Authorization": authHeader
        }
    })
        .then(response => {
            if (!response.ok) {
                throw new Error("Failed to load issues");
            }

            return response.json();
        })
        .then(myIssues => {

            // Debugging information
            console.log("Logged-in student:", student);
            console.log("My issues:", myIssues);

            // Check whether issues exist
            if (myIssues.length === 0) {
                issueList.innerHTML = "<p>No issues reported yet.</p>";
                return;
            }

            // Display student's issues
            issueList.innerHTML = "";

            myIssues.forEach(issue => {
                issueList.innerHTML += `
                    <div class="feature-card">
                        <h3>${issue.title}</h3>
                        <p><strong>Description:</strong> ${issue.description}</p>
                        <p><strong>Reported Date:</strong> ${issue.reportedDate}</p>
                        <p><strong>Status:</strong> ${issue.status}</p>
                    </div>
                `;
            });

        })
        .catch(error => {
            issueList.innerHTML = "<p>Unable to load issues.</p>";
            console.error(error);
        });
}
