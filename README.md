# SWEN20003 Semester 1, 2026
# Project 2b
# Shadow Aliens

## Running Instructions
Using IntelliJ:
1. Open the project as a Maven project in IntelliJ. 
2. Ensure Java 25 is configured in Project SDK. 
3. Create a Run Configuration: Main class: game.ShadowAliens           VM options: -DgameData=gameData.properties 
4. Run the configuration.

## Assumptions
Assuming the time of invincibility after being hit will not be added or recovered during the hitInvincible period.

## AI Statement
I acknowledge the use of AI tools to support my learning during this project. Specifically, I used AI assistance to understand how to implement rotation of enemy images and how to correctly display text in the pause screen using the Bagel framework. The AI was used as a learning aid to understand concepts and APIs, and all final code was written and adapted by myself based on that understanding.
## Code References

* None

## Design Report

### Extension
A major extension implemented from Project 1 to Project 2 was the addition of screen state management and the refactoring of gameplay systems into specialised manager classes. In Project 1, most functionality was handled directly inside the ShadowAliens class, which became difficult to maintain as more features were added. Project 2 introduced multiple game states including StartScreen, PauseScreen, BattleScreen, and EndScreen, requiring a more modular structure.
To support this, a Screen interface was introduced and implemented by each screen class. The ShadowAliens class now mainly controls transitions between screens instead of directly managing gameplay logic. This reduced coupling and improved code organisation.
Gameplay systems were also separated into dedicated manager classes. WaveManager controls enemy and powerup spawning, wave progression, and enemy updates. ProjectileManager manages all projectiles and explosions. CollisionManager centralises all collision detection and collision outcomes. ScoreManager handles score calculations and updates. These changes required methods previously inside ShadowAliens and BattleScreen to be rewritten so that behaviour was delegated to the appropriate manager.
Object-oriented principles were heavily used throughout the refactor. The Single Responsibility Principle improved maintainability by giving each class a clearly defined purpose. Polymorphism was used through abstract classes such as Enemy and PowerUp, allowing different subclasses to be updated uniformly. Encapsulation also improved because managers internally maintain their own collections and state.
### Outcome
The final codebase is significantly more modular and extensible than the original Project 1 implementation. Separating gameplay systems into manager classes simplified debugging and reduced duplicated code. For example, all collision handling is now located in CollisionManager, making gameplay behaviour easier to modify and maintain.
The new structure also makes future extensions easier to implement. Adding a new enemy type now mainly requires creating a subclass of Enemy and updating enemy creation logic in WaveManager, without modifying unrelated systems. Similarly, additional screens or powerups can be added with minimal changes to the rest of the program.
Overall, the refactor improved scalability, readability, and maintainability by applying stronger object-oriented design principles and reducing dependencies between systems.

## Design Report References

* None

