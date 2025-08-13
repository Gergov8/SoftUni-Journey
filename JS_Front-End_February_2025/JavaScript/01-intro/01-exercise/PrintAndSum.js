function sumAndPrint (start, end) {
    let sum = 0;
    let arrayOfI = ''
    for(let i = start; i <= end; i++) {
        arrayOfI += i + ' ';
        sum += i;
    }
    console.log(arrayOfI);
    console.log('Sum: ' + sum)
}

sumAndPrint(5, 10);
sumAndPrint(0, 26);