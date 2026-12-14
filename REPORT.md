# Hold the Orbit: Project Report

**Team:** Adonay Samson Gebrewold ([@Donnie2444](https://github.com/Donnie2444)) and Nanbon Tadele Alemu ([@nanbont](https://github.com/nanbont))
**Course:** Object-Oriented Programming
**Language:** Java 17+, Swing, no external libraries

---

## 1. Summary

Hold the Orbit is a 2D side-view space shooter. The player's ship defends Earth from waves of aliens. Two features set it apart:

- the difficulty **adapts** to the player after every wave;
- a **rule builder** lets the player program the game before a match with rules such as *"WHEN my health drops to 2, DO heal 3"*.

The project's main goal was to apply object-oriented design to a complete, playable program. It has 93 classes and about 4,100 lines of code.

<p align="center">
  <img src="docs/report/gameplay.jpg" width="49%" alt="Gameplay with the ship and Earth health bars, kamikaze aliens and the piercing laser">
  <img src="docs/report/battle.jpg" width="49%" alt="Armored aliens, a kamikaze, a mini alien and the boss">
</p>

---

## 2. Gameplay

| Element | Description |
|---|---|
| Ship | Moves up and down and fires automatically. 5 health, with a short invulnerability (blinking) after each hit. |
| Earth | Has its own health bar (5). Each alien that breaks through costs 1 point. The game ends when Earth or the ship reaches 0. |
| Waves | Enemies arrive in waves. Every 5th wave is a boss wave. |
| Aliens | **Standard** (1 hit), **Armored** (3 hits, shoots, shows damage), **Kamikaze** (from wave 2, locks onto the ship's height and dives), **Mini** (fast, released by the boss), **Boss** (40 hits, patrols, shoots, spawns minis). |
| Power-ups | Dropped by the boss: shield, freeze, spread shot, piercing laser (each bolt passes through up to 3 aliens). |
| Adaptive difficulty | After each wave, clear time and remaining health make the next wave harder or easier (level 1 to 12). |
| Rule builder | Up to 3 rules, each one condition plus one action (4 conditions × 5 actions). |
| High scores | Top 5 are saved to a file between sessions. |
| Feedback | Aliens flash white when hit, and the screen shakes when Earth is hit. |

<p align="center">
  <img src="docs/report/rule-builder.jpg" width="49%" alt="Rule builder screen rejecting a duplicate rule">
  <img src="docs/report/game-over.jpg" width="49%" alt="Game over screen with high scores">
</p>

---

## 3. Architecture

The code is organised by responsibility, with one package per job (separation of concerns).

| Package | Responsibility |
|---|---|
| `core` | Window, drawing panel, keyboard input, and the game loop |
| `gui` | Menu, rule builder and game screens, plus the screen manager |
| `entities` | Everything on screen: ship, aliens, projectiles, power-ups, Earth |
| `components` | Parts of the ship: weapons and shield |
| `upgrades` | Timed power-up effects |
| `combat` | Collision checks between bullets, aliens and the ship |
| `waves` | Wave creation, enemy factory and adaptive difficulty |
| `rules` | Trigger/effect rule engine |
| `interfaces` | Small shared abilities (`Movable`, `Damaging`, `Destructible`, `Shooter`, …) |
| `exceptions` | The project's own checked exceptions |
| `score`, `audio`, `util` | High scores, music, and helpers (generic entity manager, animation, image effects) |

### Game loop

`GameLoop` runs on its own thread with a **fixed time step**. It measures real time and advances the game in steps of 1/60 s. If a frame took too long to draw, it catches up on the missed steps (at most five) before drawing again. As a result, the game runs at the same real speed on fast and slow machines. The window scales the fixed 1280 × 720 game world to fit the screen.

### Screens

`ScreenManager` holds the current screen (menu, rule builder or game) and forwards every update, draw, click and key press to it. Switching screens means replacing one object (State pattern).

---

## 4. Class hierarchy

```mermaid
classDiagram
    class Entity { <<abstract>> }
    class Alien { <<abstract>> }
    class Projectile { <<abstract>> }
    Entity <|-- Alien
    Entity <|-- Projectile
    Entity <|-- Spaceship
    Entity <|-- PowerUp
    Alien <|-- StandardAlien
    Alien <|-- ArmoredAlien
    Alien <|-- KamikazeAlien
    Alien <|-- MiniAlien
    Alien <|-- BossAlien
    Projectile <|-- PlayerProjectile
    Projectile <|-- EnemyProjectile
    PlayerProjectile <|-- PiercingProjectile
```

Other hierarchies: `Screen` (3 screens), `Upgrade` (shield, freeze, weapon, piercing), `Wave` (standard, boss), `Weapon` (standard, spread, piercing), and `GameException` → `AssetLoadException`, `InvalidRuleException`.

---

## 5. Object-oriented concepts applied

| Concept | Where it is used | Benefit |
|---|---|---|
| Encapsulation | The ship's health is private; `takeHit` applies the shield, the invulnerability time and the "never below zero" rule. Earth and every entity protect their own state. | Rules cannot be broken from outside |
| Inheritance | All on-screen objects extend `Entity`; all five alien types extend `Alien`. | Shared code written once |
| Abstraction | Abstract `Entity`, `Alien`, `Weapon`, `Upgrade`, `Wave`, `Screen`. | The game works with general ideas, not details |
| Interfaces | `Movable`, `Damaging`, `Destructible`, `Shooter`, `MiniSpawner`, `InputSource`, `Trigger`, `Effect`. | Unrelated classes share abilities; low coupling |
| Polymorphism | One `update()` call drives every alien; the current wave, power-ups and rules work the same way. Overloaded `fire` methods in weapons. | New types need no changes to the code that drives them |
| Composition | The ship has a weapon, shield and power-up; a rule has a trigger and an effect. | Behaviour can be swapped at run time; fewer classes |
| Generics | `EntityManager<T extends Entity>`, used for player bullets, enemy bullets, aliens and power-ups. | Reuse with compile-time type safety |
| Exceptions | Checked `AssetLoadException` (missing image) and `InvalidRuleException` (duplicate rule). | Errors handled where they can be handled |
| Immutability | `GameState`, `WaveParameters`, `ScoreEntry`. | Safe to share, cannot change by mistake |

### Design patterns

- **Template Method:** `Upgrade` controls the power-up timer, and each power-up only defines its start, per-frame and end effect. The same idea is used in `Wave` and `Alien`.
- **Strategy:** the ship's weapon (standard, spread, piercing) is swapped at run time, and each rule trigger and effect is a strategy.
- **Factory:** `EnemyFactory` builds every alien type, `ScreenFactory` builds screens, and rule-builder options build triggers and effects.
- **State:** `ScreenManager` and its three screens.
- **Facade:** rule effects act through `GameContext`, which exposes only safe actions (heal, shield, freeze, wipe, spawn a boss).

### SOLID

- **Single responsibility:** each package and class has one job.
- **Open/Closed:** the kamikaze alien and the piercing laser were added as new classes, without changing the alien manager, the ship's update or the upgrade timer. A new rule condition only needs a new trigger class and a catalogue entry.
- **Liskov substitution:** any alien works anywhere an `Alien` is expected.
- **Interface segregation:** interfaces have one or two methods each.
- **Dependency inversion:** the ship depends on `InputSource`, the boss on `MiniFactory`, and rules on `Trigger` and `Effect`.

---

## 6. The rule builder

The rule builder is the project's main showcase of object-oriented design.

- `Trigger` ("is the condition met?") and `Effect` ("apply") are interfaces. Each condition and action is a small class.
- A `Rule` is composed of one trigger and one effect, so 9 small classes give 20 possible rules.
- Every frame, the game builds an immutable `GameState` snapshot. Triggers only read it, so they can never change the game.
- Effects act through the `GameContext` facade.
- Each rule fires once when its condition becomes true and re-arms only when it becomes false again, so it does not fire 60 times per second.
- Choosing the same condition-action pair twice throws `InvalidRuleException`, and the screen shows the error in red.

---

## 7. Testing

Besides manual play testing, headless checks were run against the game classes:

- piercing bolts hit up to three different aliens and never the same alien twice, while standard bolts still hit one;
- kamikaze aliens are built by the factory and steer toward the ship;
- Earth loses health when aliens break through, and the game ends at zero;
- the rule freeze lasts exactly 5 seconds;
- aliens flash after a hit and the screen shakes when Earth is hit;
- with slow drawing, the game loop still runs 118 of 120 expected updates in 2 seconds (the earlier loop managed 50).

---

## 8. Known limitations and future work

- `GameScreen` has several responsibilities (world, frame, HUD, overlays); it could be split into smaller classes.
- The loop thread and Swing's event thread share data without synchronisation. A Swing `Timer` or an input queue would be cleaner.
- A failed high-score save is currently ignored. It should be reported.
- `EntityManager` exposes its internal list. It should return a read-only view.

---

## 9. How to run

Requires JDK 17 or later.

```bash
git clone https://github.com/Donnie2444/hold-the-orbit.git
cd hold-the-orbit
javac -d out $(find src -name "*.java")
java -cp out holdtheorbit.Main
```

Controls: **↑/↓** or **W/S** to move, **P** or **Esc** to pause. Shooting is automatic.
