// JavaScript 
// 1. Write the JavaScript program. Find the Largest of Three Numbers
// Input
// 10 25 15
// Output
// 25 is Largest

const input = prompt("Enter numbers:");
const arr = input.split(" ").map(Number);

let lar=arr[0];
for(let i=0;i<arr.length;i++){
  if(arr[i]>lar){
    lar=arr[i];
  }
}
console.log("Largest Element:"+lar);