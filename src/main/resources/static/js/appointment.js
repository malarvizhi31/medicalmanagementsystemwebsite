async function addAppointment() {
    const patientId = document.getElementById("appointmentPatientId").value;
    const doctorName = document.getElementById("doctorName").value;
    const appointmentDate = document.getElementById("appointmentDate").value;
    const description = document.getElementById("description").value;

    const messageBox = document.getElementById("messageBox");

    if (!patientId || !doctorName || !appointmentDate || !description) {
        messageBox.textContent = "❌ All fields are required!";
        messageBox.className = "message error";
        return;
    }

    const appointmentData = {
        doctorName,
        appointmentDate,
        description
    };

    try {
        const response = await fetch(`http://localhost:8080/api/appointments/register/${patientId}`, {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify(appointmentData),
        });

        if (!response.ok) {
            throw new Error(`Server Error: ${response.status} - ${response.statusText}`);
        }

        const result = await response.json();
        messageBox.textContent = `✅ Appointment successfully added for Patient ID: ${patientId}`;
        messageBox.className = "message success";
    } catch (error) {
        console.error("Connection error:", error);
        messageBox.textContent = "❌ Connection error! Please check if the backend is running.";
        messageBox.className = "message error";
    }
}
