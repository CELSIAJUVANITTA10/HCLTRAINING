// Day 41: Predict each output BEFORE running this file.
// Answers and explanations: answers.md
const puzzles = [
  ['5' + 2, '5' - 2],
  [true + 1, false + 1],
  [null + 1, undefined + 1],
  [0 == false, 0 === false],
  [Boolean('false'), Boolean('')],
  [Number('  '), Number('12x')],
  [typeof null],
  [typeof NaN, Number.isNaN(NaN)],
  [Array.isArray([]), [] == false],
  [String([1, 2]), [1, 2] + [3, 4]],
  [(() => { const result = value; var value = 7; return result; })(), typeof missingName],
  [square(3)],
  [(() => { try { return typeof later; } catch (e) { return e.name; } let later = 8; })()],
  [(() => { let x = 10; { let x = 20; } return x; })()],
  [(() => { function outer() { let n = 0; return () => ++n; } const c = outer(); return [c(), c()]; })()]
];
function square(n) { return n * n; }
puzzles.forEach((p, i) => console.log(`${i + 1}:`, ...p));
