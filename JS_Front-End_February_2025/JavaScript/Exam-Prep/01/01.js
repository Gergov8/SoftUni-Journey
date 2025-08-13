function farmManagementSystem(input) {
    const n = Number(input.shift());
    const farmers = {};

    // Process initial farmers
    for (let i = 0; i < n; i++) {
        const [name, area, tasksStr] = input[i].split(" ");
        const tasks = tasksStr.split(",");
        farmers[name] = {
            area,
            tasks: new Set(tasks)
        };
    }

    // Process commands
    for (let i = n; i < input.length; i++) {
        const commandLine = input[i];
        if (commandLine === "End") break;

        const [command, name, param1, param2] = commandLine.split(" / ");

        if (command === "Execute") {
            const area = param1;
            const task = param2;
            if (farmers[name].area === area && farmers[name].tasks.has(task)) {
                console.log(`${name} has executed the task: ${task}!`);
            } else {
                console.log(`${name} cannot execute the task: ${task}.`);
            }

        } else if (command === "Change Area") {
            const newArea = param1;
            farmers[name].area = newArea;
            console.log(`${name} has changed their work area to: ${newArea}`);

        } else if (command === "Learn Task") {
            const newTask = param1;
            if (farmers[name].tasks.has(newTask)) {
                console.log(`${name} already knows how to perform ${newTask}.`);
            } else {
                farmers[name].tasks.add(newTask);
                console.log(`${name} has learned a new task: ${newTask}.`);
            }
        }
    }

    // Final output
    for (const name in farmers) {
        const area = farmers[name].area;
        const tasks = Array.from(farmers[name].tasks).sort().join(", ");
        console.log(`Farmer: ${name}, Area: ${area}, Tasks: ${tasks}`);
    }
}