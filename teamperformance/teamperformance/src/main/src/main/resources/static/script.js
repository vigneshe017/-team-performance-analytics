const tableBody = document.getElementById("table-body");

fetch("http://localhost:8080/performance")
    .then(res => res.json())
    .then(data => {
        tableBody.innerHTML = "";

        data.forEach(emp => {
            const row = document.createElement("tr");
            row.innerHTML = `
        <td>${emp.employeeName}</td>
        <td>${emp.tasksCompleted}</td>
        <td>${emp.burnoutRisk}</td>
      `;
            tableBody.appendChild(row);
        });
    })
    .catch(err => console.error(err));
