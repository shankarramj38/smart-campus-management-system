
const student = JSON.parse(localStorage.getItem("student"));
const bookingList = document.getElementById("bookingList");

const authHeader = sessionStorage.getItem("authHeader");

if (!student || !authHeader) {
    window.location.href = "login.html";
} else {

    async function loadMyBookings() {

        try {
            const response = await fetch(
                "http://localhost:8080/api/bookings/my-bookings",
                {
                    headers: {
                        "Authorization": authHeader
                    }
                }
            );

            if (!response.ok) {
                throw new Error("Failed to load bookings");
            }

            const myBookings = await response.json();

            if (myBookings.length === 0) {
                bookingList.innerHTML = "<p>No bookings found.</p>";
                return;
            }

            bookingList.innerHTML = "";

            myBookings.forEach(booking => {
                bookingList.innerHTML += `
                    <div class="feature-card">
                        <h3>${booking.resourceName}</h3>
                        <p><strong>Date:</strong> ${booking.bookingDate}</p>
                        <p><strong>Purpose:</strong> ${booking.purpose}</p>
                        <p><strong>Status:</strong> ${booking.status}</p>
                    </div>
                `;
            });

        } catch (error) {
            bookingList.innerHTML = "<p>Unable to load bookings.</p>";
            console.error(error);
        }
    }

    loadMyBookings();
}
