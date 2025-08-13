function printer(array, n) {

    let myArr = [];

    for(let i = 0; i < array.length; i += n) {
        myArr.push(array[i]);
    }
    return myArr;
}

printer(['5', 
    '20', 
    '31', 
    '4', 
    '20'], 
    2
    );

printer(['dsa',
    'asd', 
    'test', 
    'tset'], 
    2
    );
printer(['1', 
    '2',
    '3', 
    '4', 
    '5'], 
    6
);
    