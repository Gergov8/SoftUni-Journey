function listOfNames (arrayOfNames) {
    arrayOfNames
        .sort((a, b) => a.localeCompare(b))
        .forEach(function(element, index ) {
            console.log(`${index + 1}.${element}`);
        });
}

listOfNames(["John", "Bob", "Christina", "Ema"]);