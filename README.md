# Number Guessing Game

This is a simple, modular Java SE (Standard Edition) console-based Number Guessing Game.  
The game allows the user to guess a randomly generated number within a specified range (1–100) and includes features like limited attempts, multiple rounds, scoring, and feedback.

## Features

- **Random Number Generation:**  
  The system generates a random number between 1 and 100 at the start of each round.
- **Limited Attempts:**  
  The user has a fixed number of attempts (default: 5) to guess the number.
- **Feedback:**  
  After each guess, the system provides feedback—whether the guess is too high, too low, or correct.
- **Multiple Rounds:**  
  After each round, the user can choose to play again.
- **Scoring System:**  
  Users earn more points for fewer attempts. Total score is displayed at the end.
- **Clean, Modular Code:**  
  The game is structured with functions for random number generation, user input, feedback, and score tracking, with clear inline comments.

## Folder Structure

```
NumberGuessingGame/
│
└── src/
     └── guessinggame/
          └── NumberGuessingGame.java
```

## How to Compile

Open your terminal in the project root directory and run:

```sh
javac src/guessinggame/NumberGuessingGame.java
```

## How to Run

After compiling, run the application with:

```sh
java -cp src guessinggame.NumberGuessingGame
```

## Requirements

- Java JDK 8 or higher
- No external libraries or frameworks required

## Usage

1. Run the game in the terminal.
2. Enter your guess when prompted. You will receive feedback after each guess.
3. Try to guess the number in as few attempts as possible to maximize your score.
4. After each round, you can choose to play again or exit.
5. Your total score is displayed at the end of the session.

---

Happy coding!