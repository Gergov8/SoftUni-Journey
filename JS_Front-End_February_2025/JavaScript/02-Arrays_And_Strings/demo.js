let myArr = [10, 20, 30, 40, 50, 60, 70];

console.log(myArr);
console.log(myArr[2]);
console.log(myArr.length);
console.log(myArr[myArr.length - 1]);

myArr[2] = 33;

console.log(myArr[2]);

myArr[7] = 77;

console.log(myArr);
console.log(myArr.length);

myArr[9] = 90;

console.log(myArr);
console.log(myArr.length);
console.log(myArr[8]);

myArr.push(95);
console.log(myArr[myArr.length - 1]);
