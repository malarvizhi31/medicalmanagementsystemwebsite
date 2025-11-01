function startQrScanner() {
    const html5QrCode = new Html5Qrcode("reader");

    html5QrCode.start(
        { facingMode: "environment" },
        { fps: 10, qrbox: 250 },
        qrCodeMessage => {
            document.getElementById('patientCode').value = qrCodeMessage;
            fetchPatient(); // call fetchPatient automatically
            html5QrCode.stop();
        },
        errorMessage => {
            console.log("QR error: ", errorMessage);
        }
    ).catch(err => console.log(err));
}
