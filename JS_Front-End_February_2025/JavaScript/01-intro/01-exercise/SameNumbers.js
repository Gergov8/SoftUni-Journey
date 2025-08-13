function sameNums (num) {

    let same = true;
    let asString = num.toString();
    let first = asString[0];

    let sum = num.toString().split("")
    .reduce((sum, digit) =>
        sum + parseInt(digit), 0)

    for(let char of asString) {
      

        if (char != first) {
            same = false;
        }
    }
    
    console.log(same);
    console.log(sum);
}

sameNums(2222222);
sameNums(1234);