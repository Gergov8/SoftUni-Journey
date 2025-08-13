function solve(input) { 

    input.sort(function(a, b){
        return a - b;
    });

    const counter = [...new Array(input.length).keys()];

    return counter.reduce(function(result, i){
        if ( i % 2 == 0 ) {
            return [ ...result, input.shift() ];
        } else {
            return [ ...result, input.pop() ];
        }
    }, []);

}

console.log( solve([1, 65, 3, 52, 48, 63, 31, -3, 18, 56]) );
// [-3, 65, 1, 63, 3, 56, 18, 52, 31, 48]
