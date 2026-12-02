
const adminAuthHeader = sessionStorage.getItem("adminAuthHeader");

// Check admin authentication
if (!localStorage.getItem("admin") || !adminAuthHeader) {
    window.location.href = "admin-login.html";
}

async function loadStudents() {

    const tableBody = document.getElementById("studentTableBody");

    try {
        const response = await fetch(
            "http://localhost:8080/api/students",
            {
                headers: {
                    "Authorization": adminAuthHeader
                }
            }
        );

        if (!response.ok) {
            throw new Error("Unable to load students");
        }

        const students = await response.json();

        tableBody.innerHTML = "";

        if (students.length === 0) {
            tableBody.innerHTML =
                '<tr><td colspan="5">No students registered.</td></tr>';
            return;
        }

        students.forEach(student => {

            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${student.id}</td>
                <td>${student.fullName}</td>
                <td>${student.email}</td>
                <td>${student.department}</td>
                <td>${student.studyYear}</td>
            `;

            tableBody.appendChild(row);
        });

    } catch (error) {
        console.error(error);

        tableBody.innerHTML =
            '<tr><td colspan="5">Error loading students.</td></tr>';
    }
}

loadStudents();
