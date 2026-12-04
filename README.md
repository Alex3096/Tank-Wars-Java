# Tank Wars — 2D Multiplayer Java Game

A two-player local arcade tank battle game built in **Java (JDK 22)**, engineered using core Object-Oriented Programming (OOP) principles including encapsulation, inheritance, and polymorphism.

## Key Features
* **Two-Player Local Combat:** Simultaneous two-player controls, tank movement, rotation, and projectile firing on a shared arena.
* **OOP Game Architecture:** Modular class hierarchy separating game objects, movable entities, tanks, projectiles, breakable/unbreakable walls, and power-ups.
* **Collision Detection & Physics:** Real-time bounding-box collision handling for tank-to-wall, tank-to-tank, projectile-to-wall, and power-up pickups.
* **2D Game Loop & Rendering:** Smooth custom rendering loop featuring health bars, lives tracking, sound effects, and win/loss game states.
* **System Design Documentation:** Includes a UML class & architecture diagram (`TankGame.drawio.pdf`) illustrating object relationships and game flow.

## Tech Stack
* **Language:** Java (JDK 22)
* **Libraries:** Java SE / AWT / Swing
* **Design & Architecture:** Object-Oriented Programming (Encapsulation, Inheritance, Polymorphism), 2D Game Loop, UML (`draw.io`)

## Controls

| Action | Player 1 | Player 2 |
| :--- | :---: | :---: |
| **Forward** | `W` | `Up Arrow` |
| **Backward** | `S` | `Down Arrow` |
| **Rotate Left** | `A` | `Left Arrow` |
| **Rotate Right** | `D` | `Right Arrow` |
| **Shoot** | `Space` | `Enter` |

## Project Structure
```text
├── TankGame/                 # Java source packages, Launcher.java, game engine, and media assets
├── TankGame.drawio.pdf       # UML class & architecture diagram
├── LICENSE                   # Project license
└── .gitignore                # Excludes compiled classes and IDE files
```

## How to Build & Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com
   cd Tank-Wars-Java
   ```

2. **Open in IntelliJ IDEA:**
   * Launch **IntelliJ IDEA**, click **File > Open**, and select the cloned `Tank-Wars-Java` folder.
   * Ensure **Project SDK** is set to **JDK 22** under **File > Project Structure**.
   * Mark `TankGame/src` as **Sources Root** (if not detected automatically).

3. **Run the Game:**
   * Open `Launcher.java` and click the green **Run** button (or press `Ctrl + F9` to build and run `Launcher`).

