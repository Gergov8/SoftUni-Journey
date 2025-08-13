function fruitPriceCalc (fruitType, weight, pricePerKilo) {
    for(let i = 0; i <= 2; i++) {
        weight = weight / 10;
    }
    let totalPrice = weight * pricePerKilo;
    console.log('I need $' + totalPrice.toFixed(2) + ' to buy ' + weight.toFixed(2) + ' kilograms ' + fruitType + '.' )
}

fruitPriceCalc('orange', 2500, 1.80);
fruitPriceCalc('apple', 1563, 2.35);