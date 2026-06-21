What is Spring Boot?
*a box of furniture parts that comes with a massive, complicated instruction manual.
You have to put everything together yourself before you can even use it.

What is Maven?
*An automated project assistant that downloads the external code libraries you need, compiles your
code, and packages your app.

What is the purpose of pom.xml?
*Your project's configuration shopping list. It tells Maven your project name your Java version, and
exactly which libraries to download.

What is the purpose of application.properties?
*The central control panel file where you set environment configurations, like database login
details or server port numbers.

What does @SpringBootApplication do?
*A shortcut tag placed at the start of your code that turns on autoconfiguration,
scans your folders for components, and launches the app.

Why do developers use dependency management tools such as Maven?
*To stop downloading files manually from websites. You type the name of a
library, and Maven automatically fetches it and its hidden sub-files.

What is a REST API?
*A digital messenger or "waiter" that lets two different programs
(like a frontend website and a backend database) talk to each other over the web.

What is JSON?
*A clean, text-based format using simple labels and values to pass data between computers.

What is Dependency Injection?
*Instead of a class building the objects it needs from scratch, Spring Boot
builds them separately and passes them into the class automatically.

# **Research and explain the purpose of each package in your README.**
controller
The entry point. It receives web requests from the user and hands back the final response.
service
The brain of the app. It handles all the business rules, calculations, and decision-making logic.

repository
The database connector. It takes care of saving, updating, and fetching data from the database.

entity
The database blueprint. These classes map out exactly how the tables inside the database look.

dto (Data Transfer Object)
The shipping boxes. They package and transport only the specific data needed across the web,
keeping private data hidden.

config
The setup center. It contains the global settings and customized configurations for the whole application.

exception
The error handler. It catches system glitches and turns them into clean, helpful error messages for the user.