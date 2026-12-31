# Day 41 — JavaScript Language Basics

## Tasks
1. Open puzzles.js and predict the outputs of all 15 snippets before running them.
2. Write why each result occurs, then compare with answers.md.
3. Study closures.js: createCounter and once.
4. Run the tests with Node.js 18+ (no dependencies).

## Commands (PowerShell / terminal)
```powershell
node puzzles.js
node test.js
```

## Closure intuition
A closure is a function that retains access to variables from its lexical scope even after the outer function returns.
- Counter: each factory call creates a separate private count.
- once: the first invocation executes the function; later calls reuse the first result (or rethrow the cached error). Later arguments are ignored.

## Interview checks
- Why is `typeof null` equal to `object`?
- Difference between `==` and `===`?
- Difference between var and let hoisting?
- Why does the counter retain its value?
- Why mark once as called before invoking fn? To prevent reentrant execution.

No browser or npm installation is required beyond Node.js itself.
