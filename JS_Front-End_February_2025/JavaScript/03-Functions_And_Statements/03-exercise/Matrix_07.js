function printMatrix(n) {
    const row = Array(n).fill(n).join(' ');
    for (let i = 0; i < n; i++) {
      console.log(row);
    }
  }
  
  // Example usage:
  printMatrix(3);
  // Output:
  // 3 3 3
  // 3 3 3
  // 3 3 3
  
  printMatrix(7);
  // Output:
  // 7 7 7 7 7 7 7
  // 7 7 7 7 7 7 7
  // 7 7 7 7 7 7 7
  // 7 7 7 7 7 7 7
  // 7 7 7 7 7 7 7
  // 7 7 7 7 7 7 7
  // 7 7 7 7 7 7 7
  
  printMatrix(2);
  // Output:
  // 2 2
  // 2 2