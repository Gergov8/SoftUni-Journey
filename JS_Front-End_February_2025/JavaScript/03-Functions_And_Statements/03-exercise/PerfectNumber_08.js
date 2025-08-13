function isPerfectNumber(num) {
    let sum = 0;
  
    // Loop from 1 to num/2 to find proper divisors
    for (let i = 1; i <= num / 2; i++) {
      if (num % i === 0) {
        sum += i;
      }
    }
  
    if (sum === num) {
      console.log("We have a perfect number!");
    } else {
      console.log("It's not so perfect.");
    }
  }


  // Example usage:
isPerfectNumber(6);        // Output: We have a perfect number!
isPerfectNumber(28);       // Output: We have a perfect number!
isPerfectNumber(1236498);  // Output: It's not so perfect.