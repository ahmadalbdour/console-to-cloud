// Section 7.6: JavaScript for Java developers. Run it with: node js-for-java-devs.js
// (or paste it into the browser console, F12).

// 1. Variables: const by default, let when it changes. Never var.
const title = "Java from Zero";
let minutes = 12;
minutes += 20;
console.log("1.", title, minutes);

// 2. Types belong to values, not variables (dynamic typing).
let x = 10;
console.log("2.", typeof x);
x = "ten";
console.log("2.", typeof x);

// 3. One number type, and the surprises of +
console.log("3.", 7 / 2, 0.1 + 0.2, "5" + 3, "5" - 3);

// 4. == converts types; === does not. Always use ===
console.log("4.", 5 == "5", 5 === "5", null == undefined, null === undefined);

// 5. Arrays and objects: like ArrayList and a Map, written as literals
const lessons = [
  { title: "Welcome to Java", minutes: 12 },
  { title: "Your first program", minutes: 20 },
  { title: "Variables and types", minutes: 25 },
];
console.log("5.", lessons.length, lessons[1].title);

// 6. Arrow functions and array methods: like Java streams (2.20)
const total = lessons.map((l) => l.minutes).reduce((a, b) => a + b, 0);
const long = lessons.filter((l) => l.minutes >= 20).map((l) => l.title);
console.log("6.", total, long);

// 7. Template literals instead of string concatenation
console.log(`7. ${title} has ${lessons.length} lessons (${total} min)`);

// 8. Functions with default parameters; destructuring
function formatPrice(price = 0) {
  return price === 0 ? "Free" : `$${price}`;
}
const { title: first } = lessons[0];
console.log("8.", formatPrice(), formatPrice(29.99), first);

// 9. Missing values: undefined, and the ?. and ?? operators
const course = { title: "SQL & Databases", rating: null };
console.log("9.", course.price, course.rating?.average, course.rating?.average ?? "no ratings yet");

// 10. Errors: try / catch / throw, like Java (2.14)
try {
  JSON.parse("{ not json }");
} catch (error) {
  console.log("10.", error.name + ":", error.message);
}
