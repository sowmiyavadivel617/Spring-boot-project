function loginid(event) {
    event.preventDefault();

    let mail = document.getElementById("mailbox").value;
    let password = document.getElementById("passwordbox").value;

    if (mail === "sowmiya@123" && password === "sow@17") {
        window.location.href = "/add_employee";
    } else {
        document.getElementById("error").innerText =
            "Invalid Email or Password";
    }
}