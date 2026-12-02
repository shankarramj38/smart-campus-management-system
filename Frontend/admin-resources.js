
const adminAuthHeader = sessionStorage.getItem("adminAuthHeader");

// Check admin authentication
if (!localStorage.getItem("admin") || !adminAuthHeader) {
    window.location.href = "admin-login.html";
}

document.addEventListener("DOMContentLoaded", () => {
    loadResources();
});

async function loadResources() {

    const tableBody = document.getElementById("resourceTableBody");

    try {
        const response = await fetch(
            "http://localhost:8080/api/resources",
            {
                headers: {
                    "Authorization": adminAuthHeader
                }
            }
        );

        if (!response.ok) {
            throw new Error("Failed to load resources");
        }

        const resources = await response.json();

        tableBody.innerHTML = "";

        if (resources.length === 0) {
            tableBody.innerHTML =
                "<tr><td colspan='7'>No resources found</td></tr>";
            return;
        }

        resources.forEach(resource => {

            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${resource.id}</td>
                <td>${resource.resourceName}</td>
                <td>${resource.resourceType}</td>
                <td>${resource.location}</td>
                <td>${resource.capacity}</td>
                <td>${resource.available}</td>
                <td>
                    <button onclick="editResource(${resource.id})">Edit</button>

                    <button onclick="toggleAvailability(${resource.id}, ${resource.available})">
                        ${resource.available ? "Mark Unavailable" : "Mark Available"}
                    </button>

                    <button onclick="deleteResource(${resource.id})">Delete</button>
                </td>
            `;

            tableBody.appendChild(row);
        });

    } catch (error) {
        console.error(error);

        tableBody.innerHTML =
            "<tr><td colspan='7'>Unable to load resources</td></tr>";
    }
}


async function deleteResource(resourceId) {

    const confirmDelete = confirm(
        "Are you sure you want to delete this resource?"
    );

    if (!confirmDelete) {
        return;
    }

    try {
        const response = await fetch(
            `http://localhost:8080/api/resources/${resourceId}`,
            {
                method: "DELETE",
                headers: {
                    "Authorization": adminAuthHeader
                }
            }
        );

        if (!response.ok) {
            const errorText = await response.text();
            alert("Error " + response.status + ": " + errorText);
            return;
        }

        alert("Resource deleted successfully!");

        loadResources();

    } catch (error) {
        console.error(error);
        alert("Unable to delete resource.");
    }
}


// Add Resource
document.getElementById("resourceForm").addEventListener("submit", async function(event) {

    event.preventDefault();

    const resource = {
        resourceName: document.getElementById("name").value,
        resourceType: document.getElementById("type").value,
        location: document.getElementById("location").value,
        capacity: Number(document.getElementById("capacity").value),
        available: true
    };

    try {
        const response = await fetch(
            "http://localhost:8080/api/resources",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": adminAuthHeader
                },
                body: JSON.stringify(resource)
            }
        );

        if (!response.ok) {
            const errorText = await response.text();
            alert("Error " + response.status + ": " + errorText);
            return;
        }

        alert("Resource added successfully!");

        document.getElementById("resourceForm").reset();

        loadResources();

    } catch (error) {
        console.error(error);
        alert("Unable to add resource.");
    }
});


async function editResource(resourceId) {

    try {
        const response = await fetch(
            `http://localhost:8080/api/resources/${resourceId}`,
            {
                headers: {
                    "Authorization": adminAuthHeader
                }
            }
        );

        if (!response.ok) {
            alert("Unable to fetch resource details.");
            return;
        }

        const resource = await response.json();

        const newName = prompt("Enter Resource Name:", resource.resourceName);
        if (newName === null) return;

        const newType = prompt("Enter Resource Type:", resource.resourceType);
        if (newType === null) return;

        const newLocation = prompt("Enter Location:", resource.location);
        if (newLocation === null) return;

        const newCapacity = prompt("Enter Capacity:", resource.capacity);
        if (newCapacity === null) return;

        if (!newName.trim() || !newType.trim() ||
            !newLocation.trim() || !newCapacity.trim() ||
            !Number.isInteger(Number(newCapacity)) ||
            Number(newCapacity) <= 0) {

            alert("Please enter valid resource details.");
            return;
        }

        const updatedResource = {
            resourceName: newName.trim(),
            resourceType: newType.trim(),
            location: newLocation.trim(),
            capacity: Number(newCapacity),
            available: resource.available
        };

        const updateResponse = await fetch(
            `http://localhost:8080/api/resources/${resourceId}`,
            {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": adminAuthHeader
                },
                body: JSON.stringify(updatedResource)
            }
        );

        if (!updateResponse.ok) {
            alert("Unable to update resource.");
            return;
        }

        alert("Resource updated successfully!");

        loadResources();

    } catch (error) {
        console.error(error);
        alert("Something went wrong while updating resource.");
    }
}


// Toggle Resource Availability
async function toggleAvailability(resourceId, currentStatus) {

    const newStatus = !currentStatus;

    try {
        const response = await fetch(
            `http://localhost:8080/api/resources/${resourceId}`,
            {
                method: "PUT",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": adminAuthHeader
                },
                body: JSON.stringify({
                    available: newStatus
                })
            }
        );

        if (!response.ok) {
            alert("Unable to update availability.");
            return;
        }

        alert("Resource availability updated!");

        loadResources();

    } catch (error) {
        console.error(error);
        alert("Unable to update resource availability.");
    }
}
