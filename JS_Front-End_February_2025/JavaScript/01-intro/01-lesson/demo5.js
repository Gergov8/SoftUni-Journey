let falsy = null || 0 || false;

console.log(falsy);

let truthy = null || 5 || false;

console.log(truthy);

// Falsy values
false
null
undefined
0
0n
''
NaN

console.log(Boolean(-1));
// Негативните числа също връщат true