document.addEventListener("DOMContentLoaded", function() {
    document.getElementById("viewBtn").addEventListener("click", async function() {
        const patientId = document.getElementById("patientId").value.trim();
        if (!patientId) {
            alert("Please enter Patient ID");
            return;
        }

        try {
            // Fetch patient to ensure it exists
            const patientRes = await fetch(`http://localhost:8080/api/patients/${patientId}`);
            if (patientRes.status === 404) {
                alert("Patient not found!");
                return;
            }
            const patient = await patientRes.json();

            // Fetch appointments by patient ID
            const res = await fetch(`http://localhost:8080/api/appointments/patient/${patient.id}`);
            if (res.status === 404) {
                alert("No appointments found!");
                document.getElementById("appointmentsTable").style.display = "none";
                return;
            }

            const appointments = await res.json();
            const tbody = document.getElementById("appointmentsBody");
            tbody.innerHTML = "";

            if (appointments.length === 0) {
                tbody.innerHTML = "<tr><td colspan='4'>No appointments found</td></tr>";
            } else {
                appointments.forEach(a => {
                    const tr = document.createElement("tr");
                    tr.innerHTML = `
                        <td>${a.doctorName}</td>
                        <td>${new Date(a.appointmentDate).toLocaleString()}</td>
                        <td>${a.symptoms || '-'}</td>
                        <td>${a.status}</td>
                    `;
                    tbody.appendChild(tr);
                });
            }

            document.getElementById("appointmentsTable").style.display = "table";
        } catch (err) {
            console.error(err);
            alert("Error fetching appointments!");
        }
    });
});
