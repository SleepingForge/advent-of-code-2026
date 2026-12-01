import fs from "fs";

const input = fs
  .readFileSync(new URL("./input", import.meta.url))
  .toString()
  .split(/\r?\n/)
  .map(id => Number(id));

let idCount: { [key: number]: number } = {}

// Count
input.forEach(id => {
  if (!!idCount[id]) {
    idCount[id] = ++idCount[id];
  } else {
    idCount[id] = 1;
  }
});

// Sort
const idsByCount = Object.entries(idCount)
  .map(([id, count]) => ({
    id: Number(id),
    count,
  }))
  .sort((a, b) => b.count - a.count);

// Part 1
console.log(idsByCount[0].id * idsByCount[1].id * idsByCount[2].id)

// Part 2
console.log(idsByCount[idsByCount.length - 1].id * idsByCount[idsByCount.length - 2].id * idsByCount[idsByCount.length - 3].id)
