function loadingBar(percent) {
    const completed = percent / 10;
    const bar = '%'.repeat(completed) + '.'.repeat(10 - completed);
  
    if (percent === 100) {
      console.log("100% Complete!");
      console.log(`[${bar}]`);
    } else {
      console.log(`${percent}% [${bar}]`);
      console.log("Still loading...");
    }
  }
  
  // Example usage:
  loadingBar(30);
  // Output:
  // 30% [%%%.......]
  // Still loading...
  
  loadingBar(50);
  // Output:
  // 50% [%%%%%.....]
  // Still loading...
  
  loadingBar(100);
  // Output:
  // 100% Complete!
  // [%%%%%%%%%%]