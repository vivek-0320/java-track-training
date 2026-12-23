const loginForm = document.getElementById("loginForm");
const message = document.getElementById("message");

loginForm.addEventListener("submit", function (event) {
    event.preventDefault();

    const email = document.getElementById("email").value.trim().toLowerCase();
    const passwordInput = document.getElementById("password");
    const password = passwordInput.value;

    function showMessage(text, color) {
        message.innerText = text;
        message.style.color = color;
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
        !user || typeof user.email !== "string" || typeof user.password !== "string"
    )) {
        showMessage("Saved user data is invalid.", "red");
        return;
    }

    const user = users.find(user =>
        user.email.trim().toLowerCase() === email && user.password === password
    );

    if (!user) {
        showMessage("Invalid email or password.", "red");
        return;
    }

    if (typeof user.name !== "string" || !user.name.trim()) {
        showMessage("Saved user data is invalid.", "red");
        return;
    }

    const currentUser = {
        name: user.name,
        email: user.email.trim().toLowerCase()
    };

    try {
        localStorage.setItem("currentUser", JSON.stringify(currentUser));
    } catch (error) {
        showMessage("Unable to save the current user in browser storage.", "red");
        return;
    }

    passwordInput.value = "";
    window.location.href = "userDetails.html";
});
