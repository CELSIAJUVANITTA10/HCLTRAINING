// Shared script for login, register, and todos pages
const SERVER_URL = "http://localhost:8081";
const token = localStorage.getItem("token");

// Login page logic
// function login() {
//     const email = document.getElementById("email").value;
//     const password = document.getElementById("password").value;

//     fetch(`${SERVER_URL}/auth/login`, {
//         method: "POST",
//         headers: { "Content-Type": "application/json" },
//         body: JSON.stringify({ email, password })
//     })
//     .then(response => {
//         if (!response.ok) {
//             throw new Error(data.message || "Login failed");
//         }
//         return response.json();
//     })
//     .then(data => {
//         localStorage.setItem("token", data.token);
//         window.location.href = "todos.html";
//     })
//     .catch(error => {
//         alert(error.message);
//     });
// }

// function login() {
//     const email = document.getElementById("email").value;
//     const password = document.getElementById("password").value;

//     fetch(`${SERVER_URL}/auth/login`, {
//         method: "POST",
//         headers: { "Content-Type": "application/json" },
//         body: JSON.stringify({ email, password })
//     })
//     .then(async response => {
//         const data = await response.json();

//         if (!response.ok) {
//             throw new Error(data.message || "Login failed");
//         }

//         return data;
//     })
//     .then(data => {
//         localStorage.setItem("token", data.token);
//         window.location.href = "todos.html";
//     })
//     .catch(error => alert(error.message));
// }

function login() {
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    fetch(`${SERVER_URL}/auth/login`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
    })
    .then(async response => {
        const text = await response.text();
        let data;

        try {
            data = JSON.parse(text);
        } catch {
            data = { message: text };
        }

        if (!response.ok) {
            throw new Error(data.message || "Login failed");
        }

        return data;
    })
    .then(data => {
        localStorage.setItem("token", data.token);
        window.location.href = "todos.html";
    })
    .catch(error => alert(error.message));
}

// Register page logic
// function register() {
//     const email = document.getElementById("email").value;
//     const password = document.getElementById("password").value;

//     fetch(`${SERVER_URL}/auth/register`, {
//         method: "POST",
//         headers: { "Content-Type": "application/json" },
//         body: JSON.stringify({ email, password })
//     })
//     .then(response => {
//         if (response.ok) {
//             alert("Registration Successful, Please Login!");
//             window.location.href = "login.html";
//         } else {
//             return response.json().then(data => {
//                 throw new Error(data.message || "Registration failed");
//             });
//         }
//     })
//     .catch(error => alert(error.message));
// }


function register() {
    const email = document.getElementById("email").value;
    const password = document.getElementById("password").value;

    fetch(`${SERVER_URL}/auth/register`, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ email, password })
    })
    .then(async response => {
        const message = await response.text();

        if (!response.ok) {
            throw new Error(message || "Registration failed");
        }

        alert("Registration Successful, Please Login!");
        window.location.href = "login.html";
    })
    .catch(error => alert(error.message));
}

// Todo page logic
function createTodoCard(todo) {
    const card = document.createElement("div");
    card.className = "todo-card";

    const checkbox = document.createElement("input");
    checkbox.type = "checkbox";
    checkbox.checked = todo.isCompleted;

    checkbox.addEventListener("change", function () {
        updateTodoStatus(todo.id, checkbox.checked);
    });

    const span = document.createElement("span");
    span.textContent = todo.title;

    if (todo.isCompleted) {
        span.style.textDecoration = "line-through";
        span.style.color = "gray";
    }

    const deleteBtn = document.createElement("button");
    deleteBtn.textContent = "Delete";
    deleteBtn.onclick = function () {
        deleteTodo(todo.id);
    };

    card.appendChild(checkbox);
    card.appendChild(span);
    card.appendChild(deleteBtn);

    return card;
}

function loadTodos() {
    const token = localStorage.getItem("token");
    if (!token) {
        alert("Please Login first");
        window.location.href = "login.html";
        return;
    }

    fetch(`${SERVER_URL}/api/v1/todo`, {
        method: "GET",
        headers: {
            Authorization: `Bearer ${token}`
        }
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to get todos");
        }
        return response.json();
    })
    .then(todos => {
        const todoList = document.getElementById("todo-list");
        todoList.innerHTML = "";

        if (!todos || todos.length === 0) {
            todoList.innerHTML = '<p id="empty-message">No Todos yet. Add one below!</p>';
        } else {
            todos.forEach(todo => {
                todoList.appendChild(createTodoCard(todo));
            });
        }
    })
    .catch(error => {
        document.getElementById("todo-list").innerHTML =
            '<p style="color:red">Failed to load Todos!</p>';
    });
}

// function addTodo() {
//     const todoText = document.getElementById("new-todo").value.trim();

//     if(!todoText)return;

//     fetch(`${SERVER_URL}/api/v1/todo/create`, {
//         method: "POST",
//         headers: {
//             "Content-Type": "application/json",
//             Authorization: `Bearer ${token}`
//         },
//         body: JSON.stringify({
//             title: todoText,
//             isCompleted: false
//         })
//     })
//     .then(response => {
//         if (!response.ok) {
//             throw new Error("Failed to add todo");
//         }
//         return response.json();
//     })
//     .then(newTodo => {
//         input.value = "";
//         loadTodos();
//     })
//     .catch(error => {
//         alert(error.message);
//     });
// }

function addTodo() {
    const input = document.getElementById("new-todo");
    const todoText = input.value.trim();

    if (!todoText) return;

    fetch(`${SERVER_URL}/api/v1/todo/create`, {
        method: "POST",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${localStorage.getItem("token")}`
        },
        body: JSON.stringify({
            title: todoText,
            isCompleted: false
        })
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to add todo");
        }
        return response.json();
    })
    .then(() => {
        input.value = "";
        loadTodos();
    })
    .catch(error => alert(error.message));
}

// function updateTodoStatus(todo) {
//     fetch(`${SERVER_URL}/api/v1/todo`, {
//         method: "PUT",
//         headers: {
//             "Content-Type": "application/json",
//             Authorization: `Bearer ${token}`
//         },
//         body: JSON.stringify(todo)
//     })
//     .then(response => {
//         if (!response.ok) {
//             throw new Error("Failed to update todo");
//         }
//         return response.json();
//     })
//     .then(() => loadTodos())
//     .catch(error => {
//         alert(error.message);
//     });
// }

function updateTodoStatus(id, isCompleted) {
    const todo = {
        id: id,
        isCompleted: isCompleted
    };

    fetch(`${SERVER_URL}/api/v1/todo`, {
        method: "PUT",
        headers: {
            "Content-Type": "application/json",
            Authorization: `Bearer ${localStorage.getItem("token")}`
        },
        body: JSON.stringify(todo)
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to update todo");
        }
        return response.json();
    })
    .then(() => loadTodos())
    .catch(error => alert(error.message));
}


// function deleteTodo(id) {
//     fetch(`${SERVER_URL}/api/v1/todo/${id}`, {
//         method: "DELETE",
//         headers: { "Authorization": `Bearer ${token}` },
//     })
//     .then(response => {
//         if (!response.ok) {
//             throw new Error(data.message || "Failed to delete todo");
//         }
//         return response.text();
//     })
//     .then(() => loadTodos())
//     .catch(error => {
//         alert(error.message);
//     });
// }

function deleteTodo(id) {
    fetch(`${SERVER_URL}/api/v1/todo/${id}`, {
        method: "DELETE",
        headers: {
            Authorization: `Bearer ${localStorage.getItem("token")}`
        }
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Failed to delete todo");
        }
        return response.text();
    })
    .then(() => loadTodos())
    .catch(error => alert(error.message));
}

// Page-specific initializations
document.addEventListener("DOMContentLoaded", function () {
    if (document.getElementById("todo-list")) {
        loadTodos();
    }
});