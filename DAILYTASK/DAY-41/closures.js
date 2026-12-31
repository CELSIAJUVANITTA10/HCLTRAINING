// Counter factory: each call creates an independent private count.
function createCounter(initial = 0) {
  let count = initial;
  return {
    increment() { return ++count; },
    decrement() { return --count; },
    getCount() { return count; },
    reset() { count = initial; return count; }
  };
}

// Execute fn at most once; cache even undefined or a thrown error.
function once(fn) {
  let called = false;
  let result;
  let error;
  let failed = false;
  return function (...args) {
    if (!called) {
      called = true;
      try { result = fn.apply(this, args); }
      catch (e) { failed = true; error = e; }
    }
    if (failed) throw error;
    return result;
  };
}

if (typeof module !== 'undefined') module.exports = { createCounter, once };
