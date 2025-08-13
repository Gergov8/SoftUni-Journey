function printCharsInRange(char1, char2) {
    
    let start = char1.charCodeAt(0);
    let end = char2.charCodeAt(0);

    
    if (start > end) {
        [start, end] = [end, start];  
    }

    
    let result = [];
    for (let i = start + 1; i < end; i++) {
        result.push(String.fromCharCode(i));
    }

    console.log(result.join(" "));
}

// Example usage
printCharsInRange('#', ':');  
printCharsInRange('f', 'a');  