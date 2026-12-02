
const adminAuthHeader = sessionStorage.getItem("adminAuthHeader");

// Check admin authentication
if (!localStorage.getItem("admin") || !adminAuthHeader) {
    window.location.href = "admin-login.html";
}

document.addEventListener("DOMContentLoaded", loadBookings);

async function loadBookings() {

    const tableBody = document.getElementById("bookingTableBody");

    try {
        const response = await fetch(
            "http://localhost:8080/api/bookings",
            {
                headers: {
                    "Authorization": adminAuthHeader
                }
            }
        );

        if (!response.ok) {
            throw new Error("Failed to load bookings");
        }

        const bookings = await response.json();

        tableBody.innerHTML = "";

        if (bookings.length === 0) {
            tableBody.innerHTML =
                "<tr><td colspan='7'>No bookings found</td></tr>";
            return;
        }

        bookings.forEach(booking => {

            const row = document.createElement("tr");

            row.innerHTML = `
                <td>${booking.bookingId}</td>
                <td>${booking.studentName}</td>
                <td>${booking.resourceName}</td>
                <td>${booking.bookingDate}</td>
                <td>${booking.purpose}</td>
                <td>${booking.status}</td>
                <td>
                    ${booking.status === "PENDING" ? `
                        <button onclick="updateBookingStatus(${booking.bookingId}, 'APPROVED')">
                            Approve
                        </button>

                        <button onclick="updateBookingStatus(${booking.bookingId}, 'REJECTED')">
                            Reject
                        </button>
                    ` : "No Action"}
                </td>
            `;

            tableBody.appendChild(row);
        });

    } catch (error) {
        console.error(error);

        tableBody.innerHTML =
            "<tr><td colspan='7'>Unable to load bookings</td></tr>";
    }
}


async function updateBookingStatus(bookingId, status) {

    try {
        const response = await fetch(
            `http://localhost:8080/api/bookings/${bookingId}/status?status=${status}`,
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

        alert("Booking " + status + " successfully!");

        // Reload bookings to show updated status
        loadBookings();

    } catch (error) {
        console.error(error);
        alert("Unable to update booking status.");
    }
}
