<h1 align="center">Hold the Orbit</h1>

<p align="center">
  <b>Defend Earth from waves of aliens, and program the game's rules yourself.</b><br>
  A 2D space shooter built as a complete example of object-oriented design.
</p>

<p align="center">
  A two-person project by
  <a href="https://github.com/Donnie2444"><b>Adonay Samson Gebrewold</b></a> and
  <a href="https://github.com/nanbont"><b>Nanbon Tadele Alemu</b></a><br>
  Object-Oriented Programming · Faculty of Informatics and Digital Technologies, University of Rijeka
</p>

<p align="center">
  <img src="docs/gameplay.gif" width="90%" alt="Hold the Orbit gameplay: the menu, the rule builder, waves 1 and 2, and the boss fight in wave 5">
  <br><sub>Real gameplay highlights: the rule builder, waves 1 and 2, and the boss fight in wave 5.
  <a href="docs/gameplay-full.mp4">Watch the full gameplay video (MP4, 55 s)</a></sub>
</p>

<p align="center">
  <a href="docs/Hold-the-Orbit-Project-Report.pdf"><b>Project report (PDF)</b></a> ·
  <a href="REPORT.md"><b>Report on GitHub</b></a>
</p>

---

## About the project

Hold the Orbit was made for the **Object-Oriented Programming** course at the Faculty of Informatics and Digital Technologies, University of Rijeka. It is a two-person project: we designed, programmed and documented it together.

The player's ship guards the left side of space while waves of aliens fly in from the right. The ship fires on its own, so the challenge is where you place it. Dodge enemy fire, line up your shots, and stop the aliens before they reach Earth. Earth has its own health bar, and the match ends when either the ship or Earth runs out of health.

Before a match the player can **program the game** in the rule builder, with rules such as *"WHEN my health drops to 2, DO heal 3"*.

The game was designed so that every feature lives in a class with one clear job. Abstract classes hold shared behaviour, small interfaces describe abilities, parts are combined by composition, and new rules can be added without changing the existing engine. The [project report](docs/Hold-the-Orbit-Project-Report.pdf) explains each OOP concept and where the code uses it, with UML class, activity, sequence and state diagrams.

| | |
|---|---|
| **Language** | Java 17, Swing for the window and drawing |
| **Size** | 93 classes, about 4,100 lines, 13 packages |
| **Dependencies** | None, only the JDK |
| **Team** | [Adonay Samson Gebrewold](https://github.com/Donnie2444) and [Nanbon Tadele Alemu](https://github.com/nanbont) |

---

## Contents

- [Screenshots](#screenshots)
- [Running the game](#running-the-game)
- [How to play](#how-to-play)
- [The rule builder](#the-rule-builder)
- [Object-oriented design](#object-oriented-design)
- [UML diagrams](#uml-diagrams)
- [Project structure](#project-structure)
- [Team](#team)

---

## Screenshots

<table>
  <tr>
    <td align="center"><img src="docs/report/menu.jpg" alt="Main menu"><br><sub>Main menu</sub></td>
    <td align="center"><img src="docs/report/rule-builder.jpg" alt="Rule builder"><br><sub>Rule builder, rejecting a duplicate rule</sub></td>
  </tr>
  <tr>
    <td align="center"><img src="docs/report/battle.jpg" alt="Boss wave"><br><sub>Boss wave with armored and kamikaze aliens</sub></td>
    <td align="center"><img src="docs/report/game-over.jpg" alt="Game over"><br><sub>Game over with the saved top-5 leaderboard</sub></td>
  </tr>
</table>

---

## Running the game

You only need a **JDK, version 17 or later**. Always start the game from the project folder, because images, music and the high-score file are loaded from `resources/`.

**Linux, macOS or WSL**

```bash
git clone https://github.com/Donnie2444/hold-the-orbit.git
cd hold-the-orbit
javac -d out $(find src -name "*.java")
java -cp out holdtheorbit.Main
```

**Windows (PowerShell)**

```powershell
git clone https://github.com/Donnie2444/hold-the-orbit.git
cd hold-the-orbit
javac -d out (Get-ChildItem -Path src -Recurse -Filter *.java).FullName
java -cp out holdtheorbit.Main
```

**Running the unit tests**

The tests in `test/` need no extra library. They check the rule engine, triggers, shield, high-score file, adaptive difficulty and our own exceptions.

```bash
javac -d out $(find src test -name "*.java")
java -cp out holdtheorbit.tests.TestRunner
```

---

## How to play

| Key | Action |
|---|---|
| ↑ / ↓ or W / S | Move the ship up and down |
| (automatic) | The ship fires on its own while a wave is active |
| P or Esc | Pause and resume |
| Mouse | Menu buttons and the rule builder |
| Letters, Backspace, Enter | Type your name for the leaderboard |

- Destroy the aliens before they reach Earth. Every alien that gets through costs Earth one point of health.
- Every fifth wave brings a **boss**. It releases mini-aliens and drops a power-up when it is destroyed.
- Power-ups last a few seconds: a **shield**, a **freeze** that stops every alien, a **spread shot**, or a **piercing laser** whose bolts pass through up to three aliens.
- After every wave the game checks how well you did and makes the next wave a little easier or harder.
- A good score earns a place on the **top-5 leaderboard**, which is saved between sessions.

| Enemy | Behaviour |
|---|---|
| Standard | Simple invader, one hit is enough |
| Armored | Takes several hits, fires back and looks more damaged as it loses health |
| Kamikaze | Turns towards the ship and dives at it, faster as it gets close |
| Mini | Small and quick, released by the boss |
| Boss | Patrols, shoots and spawns minis |

---

## The rule builder

On the **Configure Rules** screen the player can set up to three rules. Each rule joins one condition with one action.

| Conditions | Actions |
|---|---|
| Kill streak of N | Shield for N hits |
| Health drops to N | Heal N |
| An alien passes the middle of the screen | Freeze all aliens for 5 seconds |
| A boss is on screen | Destroy all aliens on screen |
| | Spawn a boss |

A duplicate rule is refused with an `InvalidRuleException`, and the error is shown on screen. Each rule fires once every time its condition becomes true.

---

## Object-oriented design

| Concept | Where it is used | Report |
|---|---|---|
| Information hiding and encapsulation | Every field is private. `Spaceship.takeHit()` keeps all damage rules in one place | Sections 1–2 |
| Inheritance | `Entity` → `Alien` → `KamikazeAlien`, `BossAlien`, …; `Projectile` → `PlayerProjectile` → `PiercingProjectile` | Section 3 |
| Abstraction | Abstract classes `Entity`, `Alien`, `Projectile`, `Weapon`, `Upgrade`, `Wave`, `Screen` | Section 4 |
| Composition | A `Spaceship` has a `Weapon`, an optional `Shield` and an `Upgrade`; a `Rule` has a `Trigger` and an `Effect` | Section 5 |
| Polymorphism | Overloaded `fire()` methods, coercion, the generic `EntityManager<T extends Entity>`, dynamic binding in the game loop and collisions | Section 6 |
| Subtyping and multityping | Small interfaces `Movable`, `Destructible`, `Damaging`, `Shooter`; an `Alien` is all of them at once | Section 7 |
| Exception handling | Own checked exceptions `GameException`, `AssetLoadException`, `InvalidRuleException` | Section 8 |
| Open/Closed principle | New rule conditions and actions are new classes that implement `Trigger` or `Effect`. The engine does not change | Section 9 |
| File I/O, sound, concurrency, GUI | Saved leaderboard, Java Sound music, game loop on its own thread, Swing screens | Sections 10–13 |

**Design patterns:** Template Method (`Alien.update()`), Strategy (triggers and effects), Factory (`EnemyFactory`, `ScreenFactory`), State (`ScreenManager` switching screens).

---

## UML diagrams

All diagrams are explained in the [report](docs/Hold-the-Orbit-Project-Report.pdf), in the *UML Diagrams* chapter.

**Class diagram with members**

<p align="center">
  <img src="docs/report/diagrams/uml_members1.png" width="48%" alt="Class diagram: entity hierarchy">
  <img src="docs/report/diagrams/uml_members2.png" width="48%" alt="Class diagram: spaceship, weapon and shield">
</p>

**Activity diagram: one update step of the game**

<p align="center">
  <img src="docs/report/diagrams/activity.png" width="55%" alt="Activity diagram of one game update step">
</p>

More diagrams: [sequence](docs/report/diagrams/sequence.png) ·
[state](docs/report/diagrams/states.png) ·
[inheritance](docs/report/diagrams/entities.png) ·
[interfaces](docs/report/diagrams/interfaces.png) ·
[composition](docs/report/diagrams/composition.png) ·
[rule system](docs/report/diagrams/rules.png) ·
[exceptions](docs/report/diagrams/exceptions.png)

---

## Project structure

```text
hold-the-orbit/
├── src/holdtheorbit/
│   ├── Main.java       entry point
│   ├── core/           window, drawing panel, keyboard input, game loop thread
│   ├── gui/            main menu, rule builder and game screens, screen manager
│   ├── entities/       ship, aliens, projectiles, power-ups, Earth
│   ├── components/     weapons and shield the ship is built from
│   ├── upgrades/       timed power-up effects
│   ├── combat/         collision checks
│   ├── waves/          wave creation, enemy factory, adaptive difficulty
│   ├── rules/          triggers, effects and the rule engine
│   ├── interfaces/     Movable, Destructible, Damaging, Shooter, ...
│   ├── exceptions/     the project's own checked exceptions
│   ├── score/          saved top-5 leaderboard
│   ├── audio/          background music
│   └── util/           generic entity manager, animation, image helpers
├── test/holdtheorbit/tests/   unit tests and a small test runner (no external library)
├── resources/          sprites, background, music, highscores.txt
└── docs/               report, screenshots and UML diagrams
```

---

## Team

Hold the Orbit is a two-person project. We planned the design together, wrote the code together and share the credit for the game and the report equally.

| Name | GitHub |
|---|---|
| Adonay Samson Gebrewold | [github.com/Donnie2444](https://github.com/Donnie2444) |
| Nanbon Tadele Alemu | [github.com/nanbont](https://github.com/nanbont) |

Course: Object-Oriented Programming, Faculty of Informatics and Digital Technologies, University of Rijeka.
Course instructor: Assoc. Prof. Miran Pobar, PhD.

## License

MIT, see [LICENSE](LICENSE).
