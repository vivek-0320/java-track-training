const registerForm = document.getElementById("registerForm");
const message = document.getElementById("message");

registerForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const name = document.getElementById("name").value.trim();
    const email = document.getElementById("email").value.trim().toLowerCase();
    const password = document.getElementById("password").value;
    const confirmPassword = document.getElementById("confirmPassword").value;

    function showMessage(text, color) {
        message.innerText = text;
        message.style.color = color;
    }

    if (!name) {
        showMessage("Please enter your name.", "red");
        return;
    }

    if (password.length < 6) {
        showMessage("Password must have at least 6 characters.", "red");
        return;
    }

    if (password !== confirmPassword) {
        showMessage("Passwords do not match.", "red");
        return;
    }

    let storedUsers;
    try {
        storedUsers = localStorage.getItem("users");
    } catch (error) {
        showMessage("Unable to access browser storage.", "red");
        return;
    }

    let users;
    try {
        users = storedUsers === null ? [] : JSON.parse(storedUsers);
    } catch (error) {
        showMessage("Saved user data is invalid.", "red");
        return;
    }

    if (!Array.isArray(users) || users.some(user =>
        !user || typeof user.email !== "string"
    )) {
        showMessage("Saved user data is invalid.", "red");
        return;
    }

    if (users.some(user => user.email.trim().toLowerCase() === email)) {
        showMessage("Email already registered.", "red");
        return;
    }

    users.push({ name, email, password });

    try {
        localStorage.setItem("users", JSON.stringify(users));
    } catch (error) {
        showMessage("Unable to save registration in browser storage.", "red");
        return;
    }

    showMessage("User registered.", "green");
    registerForm.reset();
});