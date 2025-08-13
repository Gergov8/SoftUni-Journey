console.log( 1 == '1'); //true
// сравнява дали са еднакви независимо от вида

console.log( 1 === '1'); //false
console.log(String(1) === '1'); //true
// сравнява дали са еднакви както и дали са от един вид

console.log(1 < '0.5'); //false
console.log(1 > '0.5'); //true
// ако имаме аритметична или сравнителна операция, която не е събиране -> превръжда и двете стойности в число

if (true) {
    console.log('condition is true')
} else {
    console.log('condition is false')
}

if (5 > 7) {
    console.log('condition is true')
} else {
    console.log('condition is false')
}