
function initializeDashboard() {
    const message = document.getElementById("message");
    let storedUser;
    try {
        storedUser = localStorage.getItem("currentUser");
    } catch (error) {
        message.textContent = "Unable to access browser storage.";
        return;
    }

    if (storedUser === null) {
        window.location.replace("login.html");
        return;
    }

    let currentUser;
    try {
        currentUser = JSON.parse(storedUser);
    } catch (error) {
        message.textContent = "Saved current user data is invalid. Please log in again.";
        return;
    }

    if (!currentUser || typeof currentUser.name !== "string" ||
        !currentUser.name.trim() || typeof currentUser.email !== "string" ||
        !currentUser.email.trim()) {
        message.textContent = "Saved current user data is invalid. Please log in again.";
        return;
    }

    document.getElementById("welcome").textContent = "Welcome " + currentUser.name;
    document.getElementById("currentUserEmail").textContent = currentUser.email;
    loadUsers();
}

function logout() {
    try {
        localStorage.removeItem("currentUser");
    } catch (error) {
        document.getElementById("message").textContent = "Unable to log out from browser storage.";
        return;
    }
    window.location.replace("login.html");
}

initializeDashboard();

function loadUsers(){
    let users= localStorage.getItem('dummyUsers')
if(!users){
    let dummyUsers=[
        {
            id:1,
            name:'Santosh Sharma',
            email: 'santosh@mail.com',
            city: 'delhi'
        },
         {
            id:2,
            name:'Rohan Mathur',
            email: 'rohan@mail.com',
            city: 'pune'
        },
         {
            id:3,
            name:'Priyanshi',
            email: 'priya@mail.com',
            city: 'Chennai'
        }
    ]
    localStorage.setItem("dummyUsers",JSON.stringify(dummyUsers))
}
displayUsers()
}
function displayUsers(){
    searchUsers()
}

function searchUsers(){
    let users = getDummyUsers()
    if (users === null) return
    let searchText = document.getElementById('searchInput').value.trim().toLowerCase()
    let matchedUsers = users.filter(user =>
        user.name.toLowerCase().includes(searchText) ||
        user.email.toLowerCase().includes(searchText) ||
        user.city.toLowerCase().includes(searchText)
    )
    let table=document.getElementById('userTable')
    table.innerHTML=""
    document.getElementById('totalUsers').innerText=users.length
    if(matchedUsers.length ===0){
        document.getElementById('emptyMessage').innerText = users.length === 0 ? 'No User Available' : 'No users found'
        return
    }
     document.getElementById('emptyMessage').innerText=''
     table.innerHTML = matchedUsers.map(() => `
        <tr>
        <td></td>
         <td></td>
          <td></td>
           <td></td>
           <td>
           <button class="btn action-btn edit-btn">Edit</button>
            <button class="btn action-btn delete-btn">Delete</button>
           </td>
        </tr>
        
        `).join("")
     matchedUsers.forEach((user, index) => {
        let row = table.rows[index]
        row.cells[0].textContent = user.id
        row.cells[1].textContent = user.name
        row.cells[2].textContent = user.email
        row.cells[3].textContent = user.city
        row.querySelector(".edit-btn").onclick = () => editUser(user.id)
        row.querySelector(".delete-btn").onclick = () => deleteUser(user.id)
     })

}

function getDummyUsers() {
    let users;
    try {
        users = JSON.parse(localStorage.getItem("dummyUsers") || "[]");
    } catch (error) {
        document.getElementById("message").innerText = "Unable to read saved user data.";
        return null;
    }
    if (!Array.isArray(users)) {
        document.getElementById("message").innerText = "Saved user data is invalid.";
        return null;
    }
    return users;
}

function saveDummyUsers(users, text) {
    try {
        localStorage.setItem("dummyUsers", JSON.stringify(users));
    } catch (error) {
        document.getElementById("message").innerText = "Unable to save changes in browser storage.";
        return;
    }
    displayUsers();
    document.getElementById("message").innerText = text;
}

function editUser(id) {
    let users = getDummyUsers();
    if (users === null) return;
    let user = users.find(user => user.id === id);
    if (!user) {
        document.getElementById("message").innerText = "User not found.";
        return;
    }
    let name = prompt("Enter name:", user.name);
    if (name === null) return;
    let email = prompt("Enter email:", user.email);
    if (email === null) return;
    let city = prompt("Enter city:", user.city);
    if (city === null) return;

    user.name = name.trim();
    user.email = email.trim();
    user.city = city.trim();
    saveDummyUsers(users, "User updated.");
}

function deleteUser(id) {
    let users = getDummyUsers();
    if (users === null) return;
    let user = users.find(user => user.id === id);
    if (!user) {
        document.getElementById("message").innerText = "User not found.";
        return;
    }
    if (!confirm("Delete " + user.name + "?")) return;
    users = users.filter(user => user.id !== id);
    saveDummyUsers(users, "User deleted.");
}

