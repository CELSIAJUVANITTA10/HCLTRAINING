# Answers — Day 41

1. `52`, `3` — + concatenates when one operand is a string; - converts numeric strings to numbers.
2. `2`, `1` — true converts to 1, false to 0.
3. `1`, `NaN` — null converts to 0, undefined converts to NaN.
4. `true`, `false` — loose equality coerces; strict equality checks types too.
5. `true`, `false` — nonempty strings are truthy, including "false"; empty strings are falsy.
6. `0`, `NaN` — whitespace becomes zero; invalid numeric text becomes NaN.
7. `object` — historical JavaScript quirk; null is not actually an object value.
8. `number`, `true` — NaN has type number and Number.isNaN checks it explicitly.
9. `true`, `true` — first uses Array.isArray; second coerces [] to an empty string then 0, matching false. Prefer strict equality.
10. `1,2`, `1,23,4` — arrays convert to comma-separated strings for string conversion and +.
11. `undefined`, `undefined` — var is hoisted and initialized to undefined; typeof an undeclared identifier also returns the string undefined.
12. `9` — function declarations are hoisted with their body.
13. `ReferenceError` — let is hoisted but inaccessible in the temporal dead zone before initialization, even with typeof.
14. `10` — inner let shadows outer let only inside its block.
15. `[1, 2]` — returned function closes over n and retains it between calls.
