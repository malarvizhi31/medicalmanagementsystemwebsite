document.addEventListener("DOMContentLoaded", function () {
    const tableBody = document.querySelector("#patientsTable tbody");
    const reloadBtn = document.getElementById("reloadBtn");

    // Function to load patient data
    async function loadPatients() {
        tableBody.innerHTML = "<tr><td colspan='9'>Loading...</td></tr>";
        try {
            const response = await fetch("http://localhost:8080/api/patients/view");
            if (!response.ok) throw new Error("Failed to fetch patients");
            
            const patients = await response.json();

            if (patients.length === 0) {
                tableBody.innerHTML = "<tr><td colspan='9'>No patients found</td></tr>";
                return;
            }

            tableBody.innerHTML = ""; // Clear previous rows

            patients.forEach(patient => {
                const row = document.createElement("tr");
                row.innerHTML = `
                    <td>${patient.id}</td>
                    <td>${patient.patientCode}</td>
                    <td>${patient.name}</td>
                    <td>${patient.email || "N/A"}</td>
                    <td>${patient.phone || "N/A"}</td>
                    <td>${patient.address || "N/A"}</td>
                    <td>${patient.age || "N/A"}</td>
                    <td>${patient.bloodGroup || "N/A"}</td>
                    <td>
                        ${patient.qrCode ? 
                            `<img src="data:image/png;base64,${patient.qrCode}" width="80"/>` : 
                            "No QR"}
                    </td>
                `;
                tableBody.appendChild(row);
            });
        } catch (error) {
            console.error("Error loading patients:", error);
            tableBody.innerHTML = "<tr><td colspan='9'>Error loading data</td></tr>";
        }
    }

    reloadBtn.addEventListener("click", loadPatients);
    loadPatients(); // Initial load
});
