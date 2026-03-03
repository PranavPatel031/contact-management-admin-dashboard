function submitForm() {
    const name = document.getElementById("name").value;
    const email = document.getElementById("email").value;
    const message = document.getElementById("message").value;

    fetch("http://localhost:8080/contact", {
        method: "POST",
        headers: {
            "Content-Type": "application/json"
           
        },
        body: JSON.stringify({
            name: name,
            email: email,
            message: message
        })
    })
    .then(response => {
        if (response.ok) {
            alert("Data submitted successfully!");
            document.getElementById("name").value = "";
            document.getElementById("email").value = "";
            document.getElementById("message").value = "";
        } else {
            alert("Error submitting data");
        }
    })
    .catch(error => {
        console.error("Error:", error);
        alert("Server error");
    });
}
