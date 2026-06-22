# Day 02 - Core Concepts Research

### Q1. What is a Java generic type? Why is <T> useful?
Java generics allow classes, interfaces, and methods to be parameterized by type. The `<T>` placeholder is incredibly useful because it allows us to design a single, reusable class (like our `Response wrapper`) that can dynamically hold any data payload type (e.g., a Single CategoryDto or a List of CategoryDtos) while maintaining strict compile-time type safety.

### Q2. What does Lombok @Builder generate behind the scenes?
Behind the scenes, `@Builder` automatically generates an inner helper class with fluent, chainable configuration methods for setting object properties, an internal private constructor, and a `.build()` method that creates and returns a clean immutable instance of the enclosing class.

### Q3. What is the Builder design pattern? When to use it?
The Builder pattern is a creational design pattern that separates the step-by-step construction of a complex object from its actual representation. It should be used when an object requires a high number of optional or mandatory fields, when you want to avoid "telescoping constructors", or when you want to make instantiation code highly readable and clean.

### Q4. What is LocalDateTime? How is it different from Date?
`LocalDateTime` is an immutable, thread-safe date-time representation introduced in Java 8's `java.time` package that models a local timeline without a timezone offset. It is significantly better than the legacy `java.util.Date` class because it is immutable, avoids complex zero-indexed months, and works seamlessly with modern concurrent applications.

### Q5. Why does a consistent response format matter to frontend developers?
A predictable and consistent response schema lets frontend developers implement standardized interceptors and mapping structures. Instead of continuously writing unique exception handling logic or custom data parsers for every distinct endpoint, they can build one global handling utility to parse payloads safely.

### Q6. What does @JsonInclude(JsonInclude.Include.NON_NULL) do?
This Jackson serialization annotation tells Spring Boot to entirely skip any field that evaluates to `null` when converting a Java object into its final JSON text string. This helps minimize network payload sizes and avoids passing meaningless empty properties down to the client.

### Q7. What is a static factory method? Why use Response.success(...) instead of new Response<>()?
A static factory method is a public static class method that encapsulates object creation logic and returns a fresh instance. Using `Response.success(...)` is preferred over direct instantiation because it provides clean, descriptive naming intent, avoids repetitive boilerplate code, and completely handles predefined attributes (like standard status codes) internally.