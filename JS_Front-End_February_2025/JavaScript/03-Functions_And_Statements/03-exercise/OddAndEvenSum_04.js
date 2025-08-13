function oddAndEvenSum(number) {
    // Convert the number to a string to easily loop through each digit
    let numStr = number.toString();
    
    // Initialize sums for odd and even digits
    let oddSum = 0;
    let evenSum = 0;
    
    // Loop through each character in the string (which represents each digit)
    for (let i = 0; i < numStr.length; i++) {
        let digit = parseInt(numStr[i]); // Convert character back to number
        
        // Check if the digit is even or odd and add it to the respective sum
        if (digit % 2 === 0) {
            evenSum += digit; // Even sum
        } else {
            oddSum += digit; // Odd sum
        }
    }
    
    // Print the result in the required format
    console.log(`Odd sum = ${oddSum}, Even sum = ${evenSum}`);
}

// Example usage
oddAndEvenSum(1000435); // Output: Odd sum = 9, Even sum = 4
oddAndEvenSum(3495892137259234); // Output: Odd sum = 54, Even sum = 22