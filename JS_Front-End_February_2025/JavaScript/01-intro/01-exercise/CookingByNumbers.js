function operations (startingNumber, ...actions) {

    let options = {
        'chop': (n) => n / 2,
        'dice': (n) => Math.sqrt(n),
        'spice': (n) => n + 1,
        'bake': (n) => n * 3,
        'fillet': (n) => n * 0.8
    };
    
    for(let action of actions) {
        let option = options[action];

        startingNumber = option(startingNumber);
        console.log(startingNumber);
    }

}


operations(9, 'dice', 'spice', 'chop', 'bake', 'fillet');