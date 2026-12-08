
# FizzBuzz

## About the Project

FizzBuzz is a Java console application that prints numbers from 1 to 100.

The application follows these rules:
- Print "Fizz" for numbers divisible by 3.
- Print "Buzz" for numbers divisible by 5.
- Print "FizzBuzz" for numbers divisible by both 3 and 5.
- Print the number itself if none of the above conditions apply.

## Technologies

- Java
- Maven
- JUnit

## Project Structure

```text
Fizzbuzz/
├── About_Author.md
├── AboutMyTeam/
│   └── TeamWorkflow.md
└── Project/
    └── src/
        ├── main/
        │   └── java/
        │       └── App.java
        └── test/
            └── java/
                └── FizzBuzzTest.java
```

## How to Run

1. Open a terminal in the `Project` directory.
2. Run the unit tests:

   ```bash
   mvn test
   ```

3. Run the application:

   ```bash
   java -cp target/classes App
   ```

## Testing

The project uses JUnit for unit testing to verify the FizzBuzz conversion rules.
