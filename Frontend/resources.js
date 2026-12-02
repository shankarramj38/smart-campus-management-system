
const resourceList = document.getElementById("resourceList");

// Fetch resources from Spring Boot
async function loadResources() {

    try {
        const authHeader = sessionStorage.getItem("authHeader");

        const response = await fetch("http://localhost:8080/api/resources", {
            method: "GET",
            headers: {
                "Authorization": authHeader
            }
        });

        if (!response.ok) {
            throw new Error("Failed to fetch resources: " + response.status);
        }

        const resources = await response.json();

        resourceList.innerHTML = "";

        if (resources.length === 0) {
            resourceList.textContent = "No resources available.";
            return;
        }

        resources.forEach(resource => {

            const card = document.createElement("div");
            card.className = "feature-card";

            const name = document.createElement("h3");
            name.textContent = resource.resourceName;

            const type = document.createElement("p");
            type.textContent = "Type: " + resource.resourceType;

            const location = document.createElement("p");
            location.textContent = "Location: " + (resource.location || "Not specified");

            const capacity = document.createElement("p");
            capacity.textContent = "Capacity: " + (resource.capacity ?? "Not specified");

            const availability = document.createElement("p");
            availability.textContent = resource.available
                ? "Available"
                : "Not Available";

            card.append(name, type, location, capacity, availability);
            resourceList.appendChild(card);
        });

    } catch (error) {
        resourceList.textContent = "Unable to load resources. Check the backend.";
        console.error(error);
    }
}

// Load resources when the page opens
loadResources();
