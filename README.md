<h1 align="center">🛰️ Hold the Orbit</h1>

<p align="center">
  <em>Keep the invaders out of Earth's orbit, one wave at a time.</em><br>
  Java · Swing · zero external libraries
</p>

---

## Overview

**Hold the Orbit** is a side-view arcade shooter. Your ship guards the left edge of space while aliens fly in from the right. Your weapon fires on its own, so the challenge is positioning: dodge enemy fire, line up your shots, and stop the aliens before they break through. Earth can only take a few breaches, so every alien that slips past costs the planet.

What makes it different is the **rule builder**. Before a match you can program the game yourself, for example *"when my health drops to 2, heal me"* or *"when a boss appears, freeze everything"*, and the game follows your rules while you play.

The project was built by a two-person team for the Object-Oriented Programming course at the University of Rijeka.

For the full design write-up (OOP concepts, UML diagrams and user guide), see the [project report](REPORT.md) or download it as a [PDF](docs/Hold-the-Orbit-Project-Report.pdf). The presentation is in [docs/Hold-the-Orbit-Presentation.pptx](docs/Hold-the-Orbit-Presentation.pptx) ([PDF version](docs/Hold-the-Orbit-Presentation.pdf)).

<p align="center">
  <img src="docs/menu.png" width="32%" alt="Main menu">
  <img src="docs/rules.png" width="32%" alt="Rule builder">
  <img src="docs/gameplay.png" width="32%" alt="Gameplay">
</p>

---

## Quick start

You only need a **JDK (version 17 or later)**. No build tools and no dependencies.

```bash
git clone https://github.com/Donnie2444/hold-the-orbit.git
cd hold-the-orbit
javac -d out $(find src -name "*.java")
java -cp out holdtheorbit.Main
```

Always start the game from the repository folder: assets are loaded from `resources/` relative to it.

---

## How to play

- Move with **↑ / ↓** (or **W / S**). Shooting is automatic.
- Press **P** or **Esc** to pause.
- Every 5th wave brings a **boss**, which releases mini-aliens and drops a power-up when it falls.
- Grab power-ups for a short boost: a **shield**, a **freeze** that stops all aliens, a **spread shot**, or a **piercing laser** whose bolts pass through up to three aliens.
- Earth has its own health bar. Every alien that reaches it takes one point; you lose when Earth or your ship runs out of health.
- Good runs earn a place on the **top-5 leaderboard**, which is saved between sessions.

**Enemies at a glance**

| Enemy | Behaviour |
|---|---|
| Standard | Simple invader, goes down in one hit |
| Armored | Tough, fires back, looks more damaged as it loses health |
| Mini | Small and quick, released by the boss |
| Kamikaze | Locks onto your height and dives at you, faster as it gets close |
| Boss | Patrols, shoots and spawns minis |

The game also watches how you perform and makes each new wave a little easier or harder to match you.

---

## The rule builder

Pick up to **three rules** on the *Configure Rules* screen. Each rule joins one condition with one action:

**Conditions:** kill streak of N · health drops to N · an alien passes the middle of the screen · a boss is on screen
**Actions:** shield for N hits · heal N · freeze all aliens for 5 s · destroy all aliens on screen · spawn a boss

Duplicate rules are rejected with an error message, and each rule fires once every time its condition becomes true.

---

## Under the hood

The code is split into small packages, each with one job:

- `core` runs the window and the 60 FPS game loop
- `gui` holds the three screens and switches between them
- `entities`, `components` and `upgrades` describe everything that moves, shoots or gets upgraded
- `waves` decides what spawns and when
- `rules` contains the trigger / effect / rule engine
- `combat`, `score`, `audio`, `exceptions`, `interfaces` and `util` support the rest

**OOP highlights**

- Shared behaviour lives in abstract classes (`Entity`, `Alien`, `Weapon`, `Upgrade`, `Wave`, `Screen`) and each subclass only adds what is different.
- Small interfaces (`Movable`, `Damaging`, `Destructible`, `Shooter`, `Trigger`, `Effect`) let the game treat very different objects the same way.
- A generic `EntityManager<T>` updates and draws any kind of entity.
- Objects are built from parts: a ship *has* a weapon and a shield, and a rule *has* a trigger and an effect.
- Snapshots such as `GameState` and `WaveParameters` are immutable.
- Errors use our own checked exceptions (`AssetLoadException`, `InvalidRuleException`).
- Patterns used: **Template Method**, **Strategy**, **Factory**, **State**.
- Adding a new rule condition or action only needs new classes, with no changes to the existing engine (Open/Closed principle).

---

## Team

| | Name | GitHub |
|---|---|---|
| 👤 | Adonay Samson Gebrewold | [@Donnie2444](https://github.com/Donnie2444) |
| 👤 | Nanbon Tadele Alemu | [@nanbont](https://github.com/nanbont) |

---

## Want to build on it?

You are free to fork the project, run it, change it and share your version. If you improve something, a pull request is very welcome. Please keep the credits to the original team.

---

## License

MIT, see [LICENSE](LICENSE).
