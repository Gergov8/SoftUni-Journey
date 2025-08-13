function employeesList (employeeName) {
    
    for (let i = 0; i < employeeName.length; i++) {
    let names = {name: employeeName[i]};
    console.log('Name: ' + names.name + ' -- Personal Number: ' + names.name.length);
    }
}

employeesList([
    'Silas Butler',
    'Adnaan Buckley',
    'Juan Peterson',
    'Brendan Villarreal'
    ]
    );

    employeesList([
        'Samuel Jackson',
        'Will Smith',
        'Bruce Willis',
        'Tom Holland'
        ]        
        );