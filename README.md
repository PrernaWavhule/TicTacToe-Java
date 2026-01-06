# Tic Tac Toe Game – Java (Human vs AI)

This project is a **console-based Tic Tac Toe game** developed using **Core Java**.  
The game allows a **Human player to compete against an AI player**, demonstrating the practical use of **Object-Oriented Programming (OOP) concepts**.

---

## 🛠️ Technologies Used
- Java (Core Java)
- Object-Oriented Programming (OOP)
- Scanner (User Input)
- Random (AI Move Generation)

---

## 🎮 Game Features
- 3×3 Tic Tac Toe board
- Human vs AI gameplay
- Random AI moves
- Row, Column, and Diagonal win detection
- Draw detection
- Console-based board display

---

## 📂 Project Structure
TicTacToe-Java/
│
├── Game.java
└── README.md

---

## ▶️ How to Run the Project

### Step 1: Clone the repository
git clone https://github.com/PrernaWavhule/TicTacToe-Java.git

### Step 2: Navigate to the project directory
cd TicTacToe-Java

### Step 3: Compile the program
javac Game.java

### Step 4: Run the game
java Game

---

## 🕹️ How to Play
- Enter **row and column values** between **0 and 2**
- Example input:
Enter row and col
1 2

- Human Player uses **X**
- AI Player uses **O**

---

## 🧠 OOP Concepts Used

### Abstraction
- Implemented using the `Player` abstract class.

### Inheritance
- `HumanPlayer` and `AIPlayer` extend the `Player` class.

### Polymorphism
- The `makeMove()` method behaves differently for human and AI players.

### Encapsulation
- Game board logic is encapsulated inside the `TicTackToe` class.

---

## 🧩 Class Overview
- **TicTackToe** – Board initialization, display, win and draw logic  
- **Player** – Abstract class defining player structure  
- **HumanPlayer** – Takes input from the user  
- **AIPlayer** – Generates random moves  
- **Game** – Main class controlling game flow

---

## ✍️ Author
**Prerna Sanjay Wavhule**

- Java Developer (Fresher)
- Skills: Core Java, OOPs, SQL, HTML, CSS, JavaScript (Basic)

---

## 📌 Future Enhancements
- GUI version using Java Swing / JavaFX
- Smarter AI using Minimax Algorithm
- Two-player (Human vs Human) mode
- Score tracking system

---

## 📄 License
This project is created for learning and practice purposes.