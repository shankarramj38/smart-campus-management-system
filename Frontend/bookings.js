
// Get resource input and suggestion list
const bookingDateInput = document.getElementById("bookingDate");

bookingDateInput.min = new Date().toLocaleDateString("en-CA");
const resourceInput = document.getElementById("resourceName");
const resourceOptions = document.getElementById("resourceOptions");

// Get authentication header
const authHeader = sessionStorage.getItem("authHeader");

// Store available resources
let availableResources = [];

// Check student authentication
if (!localStorage.getItem("student") || !authHeader) {
    window.location.href = "login.html";
}

// Load available resources
async function loadResources() {
    try {
        const response = await fetch(
            "http://localhost:8080/api/resources",
            {
                headers: {
                    "Authorization": authHeader
                }
            }
        );

        if (!response.ok) {
            throw new Error("Failed to load resources");
        }

        const resources = await response.json();

        console.log("All resources:", resources);

        // Keep only available resources
        availableResources = resources.filter(
            resource => resource.available === true
        );

        console.log("Available resources:", availableResources);

        resourceOptions.innerHTML = "";

        availableResources.forEach(resource => {
            const option = document.createElement("option");

            option.value = resource.resourceName.trim();

            resourceOptions.appendChild(option);
        });

    } catch (error) {
        alert("Unable to load resources.");
        console.error(error);
    }
}

// Submit booking request
const bookingForm = document.getElementById("bookingForm");

bookingForm.addEventListener("submit", async function(event) {
    event.preventDefault();

    const studentId = Number(
        document.getElementById("studentId").value
    );

    const resourceName = resourceInput.value.trim();

    const bookingDate = document.getElementById("bookingDate").value;

    const purpose = document.getElementById("purpose").value.trim();

    // Find matching resource by name
    const selectedResource = availableResources.find(resource =>
        resource.resourceName.trim().toLowerCase() ===
        resourceName.toLowerCase()
    );

    console.log("Typed resource:", resourceName);
    console.log("Matched resource:", selectedResource);

    // Validate resource name
    if (!selectedResource) {
        alert("Resource not found or currently unavailable. Please select a resource from the suggestions.");
        return;
    }

    try {
        const response = await fetch(
            "http://localhost:8080/api/bookings",
            {
                method: "POST",
                headers: {
                    "Content-Type": "application/json",
                    "Authorization": authHeader
                },
                body: JSON.stringify({
                    student: { id: studentId },
                    resource: { id: selectedResource.id },
                    bookingDate: bookingDate,
                    purpose: purpose
                })
            }
        );

        const responseText = await response.text();

        let data = {};

        try {
            data = JSON.parse(responseText);
        } catch {
            data = { message: responseText };
        }

        if (response.ok) {
            alert("Booking submitted successfully!");
            bookingForm.reset();
        } else {
            alert(data.message || "Booking failed!");
        }

    } catch (error) {
        alert("Unable to connect to the server.");
        console.error(error);
    }
});

// Load resources when page opens
loadResources();
