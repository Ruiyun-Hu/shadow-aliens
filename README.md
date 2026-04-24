# SWEN20003 Semester 1, 2026
# Project 1
# Shadow Aliens

## Running Instructions
Using IntelliJ:
1. Open the project as a Maven project in IntelliJ. 
2. Ensure Java 25 is configured in Project SDK. 
3. Create a Run Configuration: Main class: game.ShadowAliens           VM options: -DgameData=shadowaliens.properties 
4. Run the configuration.

## Assumptions

* None

## AI Statement
I acknowledge the use of AI tools to support my learning during this project. Specifically, I used AI assistance to understand how to implement rotation of enemy images and how to correctly display text in the pause screen using the Bagel framework. The AI was used as a learning aid to understand concepts and APIs, and all final code was written and adapted by myself based on that understanding.
## Code References

* None

## Design Report

### OOP
Encapsulation:
ShadowAliens.java lines 60 to 90 demonstrate encapsulation. The Player class manages its own state such as position, lives, and projectiles, and these are accessed through getter methods like getLives() and getProjectiles(). This ensures that internal data is protected and only modified through controlled methods.
Method Overriding:
ShadowAliens.java line 98 overrides the update(Input input) method from AbstractGame. This allows the ShadowAliens class to define custom game loop behaviour while still conforming to the framework structure.
### Design choice
The most impactful design choice is separating game logic into two states: pause and battle, controlled by the Screen class. The ShadowAliens class delegates control flow to either updatePause or updateBattle based on the current state.
This design involves the ShadowAliens and Screen classes. The Screen class encapsulates the current game state, while ShadowAliens checks this state and routes execution accordingly. This keeps logic clean and prevents mixing pause and gameplay code.
An alternative design would be to handle pause logic inside a single update method using multiple conditional statements without a dedicated class. This would result in tightly coupled logic where pause and gameplay behaviours are interwoven.
The implemented design is better because it improves readability, modularity, and maintainability. Each state has clearly defined responsibilities, making the code easier to extend, for example by adding more game states in the future. It also reduces complexity in the main game loop.

## Design Report References

* None
