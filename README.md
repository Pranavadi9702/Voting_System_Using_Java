# 🗳️ Basic Voting System

A simple **Voting System** built with **Java Swing** and **AWT**.  
This project demonstrates a **basic GUI-based voting application** where users can register, log in, and vote for one of the candidates. It is intended as a **beginner-level Java project** to practice GUI design, event handling, and object-oriented programming.

---

## ✨ Features

- **Welcome Screen**: Choose between existing user login or new user registration.
- **User Registration**:  
  - Requires username, password, email, and age.  
  - Users must be **18 or older** to register.  
- **User Login**: Existing users can log in with username and password.
- **Voting Portal**:  
  - Two candidates are available for voting.  
  - Each user can **vote only once**.  
- **Results Display**: Shows the total number of votes each candidate has received.
- **Navigation**: Back buttons are available to return to the welcome page.

---

## 🛠️ Tech Stack

- **Language**: Java  
- **GUI**: Swing & AWT  
- **Data Structure**: HashMap for user management  

---

## 🚀 How to Run

1. Clone or download this repository.  
2. Open the project in any Java IDE (e.g., IntelliJ IDEA, Eclipse, NetBeans).  
3. Compile and run the `VotingSystem.java` file.  
4. The GUI will launch, and you can start registering users, logging in, and voting.

---

## 📖 Project Flow

1. **Welcome Page** → Choose **Existing User** or **New User**  
2. **Registration** → Enter details (must be 18+)  
3. **Login** → Enter credentials  
4. **Voting Portal** → Click to access voting page  
5. **Voting Page** → Select a candidate, cast vote (only once)  
6. **Result Button** → View live voting results  

---

## ⚠️ Limitations

- User credentials (username & password) are **not securely stored** (no database, no encryption).  
- Votes and users exist **only during runtime** (data is lost once program exits).  
- Supports only **two hardcoded candidates**.  
- No advanced validation for unique emails or duplicate usernames.  

---

## 📌 Future Improvements

- Store user data and votes in a **database** (MySQL, SQLite, Firebase).  
- Add support for **multiple candidates** dynamically.  
- Secure login system with password encryption.  
- Display voting results in a **graphical format** (charts).  
- Provide an admin panel for managing candidates and users.  

---

## 🎯 Purpose

This project is intended for **students and beginners** learning:
- Basics of **Java Swing & GUI programming**
- **Event handling** with `ActionListener`
- Using **HashMap** for simple user data management
- Implementing **object-oriented principles** in a small project

---
