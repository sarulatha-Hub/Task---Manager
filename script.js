let tasks = JSON.parse(localStorage.getItem("tasks")) || [];

function addTask() {
    let title = document.getElementById("title").value.trim();
    let dueDate = document.getElementById("dueDate").value;
    let priority = document.getElementById("priority").value;

    if (title === "") {
        alert("Please enter task title");
        return;
    }

    let task = {
        title,
        dueDate,
        priority,
        done: false
    };

    tasks.push(task);
    saveTasks();
    displayTasks();

    document.getElementById("title").value = "";
    document.getElementById("dueDate").value = "";
}

function displayTasks() {
    let list = document.getElementById("taskList");
    list.innerHTML = "";

    tasks.forEach((task, index) => {
        let li = document.createElement("li");

        li.innerHTML = `
            <span>
                <strong>${task.title}</strong><br>
                <small>${task.priority} | ${task.dueDate}</small>
            </span>
            <button onclick="markDone(${index})">Done</button>
        `;

        if (task.done) li.classList.add("done");
        list.appendChild(li);
    });
}

function markDone(index) {
    tasks[index].done = true;
    saveTasks();
    displayTasks();
}

function saveTasks() {
    localStorage.setItem("tasks", JSON.stringify(tasks));
}

displayTasks();
