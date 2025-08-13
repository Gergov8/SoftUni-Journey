function stringRepeater (word, numOfRepeats) {
    let result = '';
    for(let i = 1; i <= numOfRepeats; i++) {
        result += word;
    }
    return console.log(result);
}

stringRepeater("abc", 3);
stringRepeater("String", 2);