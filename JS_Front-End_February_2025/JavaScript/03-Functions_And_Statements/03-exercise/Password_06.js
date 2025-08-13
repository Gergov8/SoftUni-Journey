function validatePassword(password) {
    let isValid = true;
  
    // Rule 1: Length between 6 and 10 characters
    if (password.length < 6 || password.length > 10) {
      console.log("Password must be between 6 and 10 characters");
      isValid = false;
    }
  
    // Rule 2: Only letters and digits
    if (!/^[a-zA-Z0-9]+$/.test(password)) {
      console.log("Password must consist only of letters and digits");
      isValid = false;
    }
  
    // Rule 3: At least 2 digits
    const digitCount = (password.match(/\d/g) || []).length;
    if (digitCount < 2) {
      console.log("Password must have at least 2 digits");
      isValid = false;
    }
  
    if (isValid) {
      console.log("Password is valid");
    }
  }
  
  // Example usage:
  validatePassword('logIn');
  // Output:
  // Password must be between 6 and 10 characters
  // Password must have at least 2 digits
  
  validatePassword('MyPass123');
  // Output:
  // Password is valid
  
  validatePassword('Pa$s$s');
  // Output:
  // Password must consist only of letters and digits
  // Password must have at least 2 digits