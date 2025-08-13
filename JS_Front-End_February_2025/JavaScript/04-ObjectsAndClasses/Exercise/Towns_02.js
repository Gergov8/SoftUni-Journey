function towns (input) {
    for (let i = 0; i < input.length; i++) {
    let inputTokens = input[i].split(' | ');
    let info = {
        town: inputTokens[0],
        latitude: parseFloat(inputTokens[1]).toFixed(2),
        longitude: parseFloat(inputTokens[2]).toFixed(2)
    }
    console.log(info);
}
}

towns(['Sofia | 42.696552 | 23.32601',
    'Beijing | 39.913818 | 116.363625']
    );