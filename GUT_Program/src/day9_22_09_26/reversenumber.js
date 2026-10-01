// 1. Write a JavaScript program to reverse a number.
// Input: 1234
//  Output: 4321
let number = prompt("Enter a number:");
let reversedNumber = 0;

while (number !== 0) {
    reversedNumber = reversedNumber * 10 + number % 10;
    number = Math.floor(number / 10);
}

console.log("Reversed Number:", reversedNumber);