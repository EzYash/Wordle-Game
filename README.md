# 🎮 Wordle Game in Java

This is a simple **console-based Wordle game** written in **Java**.  
The player has **6 attempts** to guess a randomly selected **5-letter word**.

---

## 📌 How the Game Works
- A random 5-letter word is chosen from a predefined list.
- The player enters a guess each turn.
- Feedback is given using symbols:
  - 🟩 Correct letter in the correct position
  - 🟨 Correct letter but wrong position
  - ⬜ Letter not in the word
- The player wins if the word is guessed within 6 tries.

---

## 🛠️ Technologies Used
- Java
- `Scanner` class for user input
- `Random` class for word selection

---

## ▶️ How to Run the Program
1. Make sure Java is installed on your system.
2. Save the file as `WordleGame.java`.
3. Open terminal / command prompt in the file location.
4. Compile the program:
   ```bash
   javac WordleGame.java
