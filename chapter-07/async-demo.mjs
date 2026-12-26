// Section 7.8: what "asynchronous" means. Run: node async-demo.mjs
function wait(ms, value) {
  return new Promise((resolve) => setTimeout(() => resolve(value), ms));   // a value that arrives later
}

console.log("1. ask for the courses");
const promise = wait(300, ["Java from Zero", "SQL & Databases"]);
console.log("2. the program goes on; the promise is:", promise);

const courses = await promise;                                                // wait here, without blocking
console.log("3. the courses arrived:", courses);

try {
  await Promise.reject(new Error("HTTP 404 for /courses/python-for-kids"));
} catch (error) {
  console.log("4. caught:", error.message);
}
