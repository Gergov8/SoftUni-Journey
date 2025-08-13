function checkPalindromes(numbers) {
    for (let num of numbers) {
      const strNum = num.toString();
      const reversed = strNum.split('').reverse().join('');
      console.log(strNum === reversed ? "true" : "false");
    }
  }
  
  // Example usage:
  checkPalindromes([123, 323, 421, 121]);
  // Output:
  // false
  // true
  // false
  // true
  
  checkPalindromes([32, 2, 232, 1010]);
  // Output:
  // false
  // true
  // true
  // false