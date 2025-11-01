function addPatient() {
    const name = document.getElementById('name').value.trim();
    const email = document.getElementById('email').value.trim();
    const phone = document.getElementById('phone').value.trim();
    const age = parseInt(document.getElementById('age').value);
    const bloodGroup = document.getElementById('bloodGroup').value.trim();

    if(!name || !email || !phone || !age){
        alert("Please fill all required fields");
        return;
    }

    fetch("http://localhost:8080/api/patients", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ name, email, phone, age, bloodGroup })
    })
    .then(res => {
        if(!res.ok) throw new Error("Failed to save patient");
        return res.json();
    })
    .then(data => {
        alert("Patient saved successfully!");
        // Show QR code
        const qrContainer = document.getElementById("qrContainer");
        qrContainer.innerHTML = `<p>Patient Code: ${data.patient.patientCode}</p>
                                 <img src="data:image/png;base64,${data.qrCode}" alt="QR Code" />`;

        // Clear form
        document.getElementById('name').value = '';
        document.getElementById('email').value = '';
        document.getElementById('phone').value = '';
        document.getElementById('age').value = '';
        document.getElementById('bloodGroup').value = '';
    })
    .catch(err => alert(err.message));
}
