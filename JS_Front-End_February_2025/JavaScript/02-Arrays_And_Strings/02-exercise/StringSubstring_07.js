function solve(word, sentence) {
    let current = sentence.toLowerCase();
    let wordsInText = current.split(' ');
    let result = wordsInText.indexOf(word);

    if(result >= 0) {
        console.log(word);
    } else {
        console.log(`${word} not found!`);
    }
}