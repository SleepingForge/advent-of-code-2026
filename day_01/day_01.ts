import fs from "fs";

const input = fs
  .readFileSync(new URL("./input.txt", import.meta.url), "utf8")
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

console.log(idsByCount[0].id * idsByCount[1].id * idsByCount[2].id)
