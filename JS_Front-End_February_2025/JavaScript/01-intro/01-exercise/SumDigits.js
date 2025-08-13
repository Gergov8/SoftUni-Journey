function sumOfDigits (num) {
    return console.log(num.toString().split("")
    .reduce((sum, digit) =>
        sum + parseInt(digit), 0));
}

sumOfDigits(245678);
sumOfDigits(97561);
sumOfDigits(543);