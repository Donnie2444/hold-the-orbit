<p align="center"><img src="docs/report/fidit-logo.png" width="55%" alt="University of Rijeka, Faculty of Informatics and Digital Technologies"></p>

# Hold the Orbit: Project Report

**Object-Oriented Programming · Project Report** · 📄 [Download the full report as PDF](docs/Hold-the-Orbit-Project-Report.pdf)

| | |
|---|---|
| **Students** | Adonay Samson Gebrewold ([@Donnie2444](https://github.com/Donnie2444)) and Nanbon Tadele Alemu ([@nanbont](https://github.com/nanbont)) |
| **Course** | Object-Oriented Programming, Faculty of Informatics and Digital Technologies, University of Rijeka |
| **Course instructor** | Assoc. Prof. Miran Pobar, PhD |
| **Submitted** | December 2026 |
| **Language** | Java 17+, Swing, no external libraries |

<p align="center"><img src="docs/report/menu.jpg" width="70%" alt="Main menu"></p>

## Contents

- [Introduction](#introduction)
- [System Overview](#system-overview)
- [OOP Concepts Used](#oop-concepts-used)
- [1. Information Hiding](#1-information-hiding)
- [2. Encapsulation](#2-encapsulation)
- [3. Inheritance](#3-inheritance)
- [4. Abstraction](#4-abstraction)
- [5. Composition](#5-composition)
- [6. Polymorphism](#6-polymorphism)
- [7. Subtyping and Multityping](#7-subtyping-and-multityping)
- [8. Exception Handling](#8-exception-handling)
- [9. Rule Customizability and the Open/Closed Principle](#9-rule-customizability-and-the-openclosed-principle)
- [10. File I/O: High Scores](#10-file-io-high-scores)
- [11. Sound](#11-sound)
- [12. Concurrency: the Game Loop](#12-concurrency-the-game-loop)
- [13. Graphical User Interface](#13-graphical-user-interface)
- [14. Unit Testing](#14-unit-testing)
- [UML Diagrams](#uml-diagrams)
- [User Guide](#user-guide)
- [Conclusion](#conclusion)

---

## Introduction

**Hold the Orbit** is a 2D side-view space shooter written in Java 17 with Swing and no external libraries. The player steers a spaceship up and down along the left side of the screen while it fires automatically. Waves of aliens fly in from the right. Any alien that gets past the ship hits Earth, and Earth has its own health bar. The match ends when either the ship or Earth runs out of health.

<p align="center"><img src="docs/report/gameplay.jpg" width="75%" alt="Figure 1. A match in progress: ship and Earth health bars, kamikaze aliens and the piercing laser."></p>

<p align="center"><em>Figure 1. A match in progress: ship and Earth health bars, kamikaze aliens and the piercing laser.</em></p>

The project was made for the **Object-Oriented Programming** course at the Faculty of Informatics and Digital Technologies, University of Rijeka, as the practical project of the final exam. As required for our project, it is written in Java. It is a two-person project that we, **Adonay Samson Gebrewold** (github.com/Donnie2444) and **Nanbon Tadele Alemu** (github.com/nanbont), designed and developed together. The game includes five alien types, a boss every fifth wave, four power-ups, an Earth health bar, a difficulty level that adapts to the player after every wave, a saved top-5 leaderboard, and a **rule builder** where the player programs the game before a match with rules such as “WHEN my health drops to 2, DO heal 3”.

The main goal of the project was not only to make the game playable, but to use it as a complete example of object-oriented design. Every feature was placed in a class with one clear job, and the sections of this report explain which OOP principle each part of the code applies, how it works, and why we chose it.

---

## System Overview

The program has 93 classes and about 4,100 lines of code, grouped in one root package `holdtheorbit` with thirteen main sub-packages. Each package holds one area of responsibility:

| Package | Responsibility |
|---|---|
| core | Window, drawing panel, keyboard input and the game loop thread |
| gui | Main menu, rule builder and game screens, plus the screen manager |
| entities | Everything drawn on screen: ship, aliens, projectiles, power-ups, Earth |
| components | Parts the ship is built from: weapons and shield |
| upgrades | Timed power-up effects (shield, freeze, spread, piercing) |
| combat | Collision checks between bolts, aliens and the ship |
| waves | Wave creation, enemy factory and adaptive difficulty |
| rules | Trigger / effect / rule engine behind the rule builder |
| interfaces | Small shared abilities: Movable, Destructible, Damaging, Shooter, … |
| exceptions | The project’s own checked exceptions |
| score, audio, util | High scores file, music, and helpers (generic entity manager, animation, image effects) |

At run time the flow is simple. `Main` loads the first asset and starts `Game`, which opens the window. A separate thread runs the **game loop**, which 60 times per second asks the current screen to update its objects and then repaints the panel. The `ScreenManager` decides which screen (menu, rule builder or game) receives the update, drawing and keyboard calls.

---

## OOP Concepts Used

The following object-oriented concepts are applied in the project. Each one has its own section below with the definition, how it is used in Hold the Orbit, a code excerpt, and the reasons behind the choice.

- Information hiding and encapsulation
- Inheritance and abstraction (abstract classes and interfaces)
- Composition, and how it compares with inheritance
- Polymorphism: overloading, coercion, parametric (generics) and inclusion (dynamic binding)
- Subtyping and multityping
- Exception handling with our own checked exceptions
- Rule customizability and the Open/Closed principle
- Unit tests built on our own abstract TestCase class
- File I/O, sound, concurrency and the Swing GUI

### Course learning outcomes covered

The table shows where the course learning outcomes are applied in this project.

| Outcome | Where in this report |
|---|---|
| I1. Explain class, object, data privacy, encapsulation, constructors, relationships, hierarchy, abstraction, inheritance, polymorphism | Sections 1 to 7 |
| I2. Model classes with constructors, attributes and methods with visibility, using UML | UML Diagrams: class diagrams with members (Figures 33a and 33b) and their Java code (Figures 2, 3, 8 to 10 and 35 to 37) |
| I3. Implement classes with constructors, attributes and methods | Sections 1 and 2 (Entity, Alien, Spaceship) |
| I4. Model encapsulation, association, hierarchy, inheritance, overloading and polymorphism in a class diagram | UML Diagrams: class diagrams (Figures 5, 7, 16, 17, 23, 33a and 33b), activity diagram (Figure 34), sequence and state diagrams (Figures 38 and 39) |
| I5. Implement association, hierarchy, inheritance, overloading, overriding and polymorphism | Sections 3, 5 and 6 |
| I6. Compare different implementations | Section 5 (inheritance versus composition), Section 9 (type check replaced by polymorphism) |
| I7. Apply OOP to a problem of our choice | The whole game, Sections 9 to 13, and the unit tests in Section 14 |

Each section ends with two short notes: one from the point of view of the **creator programmer** (the person who writes the class) and one from the point of view of the **user programmer** (the person who uses the class from other code).

---

## 1. Information Hiding

**Definition.** Information hiding means that a class keeps its internal data and details invisible to the rest of the program. Other classes can only reach the object through the methods it chooses to make public. In Java this is done with the access modifiers `private`, `protected` and `public`.

In Hold the Orbit we applied information hiding in three steps.

### Step 1: every attribute is private

All fields of `Entity`, the root class of everything on screen, are `private`. Not even a subclass like `Alien` can change the position or size directly. Subclasses use the protected helpers `move(dx, dy)` and `setAlive(...)`, and everyone else uses the public getters.

`src/holdtheorbit/entities/Entity.java` (lines 7–27)

```java
public abstract class Entity {
    private Vector2D position;
    private final int width;
    private final int height;
    private boolean alive;

    public Entity(double x, double y, int width, int height) {
        this.position = new Vector2D(x, y);
        this.width = width;
        this.height = height;
        this.alive = true;
    }

    public double getX() { return position.getX(); }
    public double getY() { return position.getY(); }
    public int getWidth() { return width; }
    public int getHeight() { return height; }
    public boolean isAlive() { return alive; }

    public abstract void update();
    public abstract void render(Graphics2D g);
```

*Figure 2. Entity hides its position, size and alive flag behind getters and protected helpers.*

### Step 2: instance attributes versus class attributes

An **instance attribute** belongs to one object: every alien has its own `health`. A **class attribute** is declared `static` and is shared by all objects of the class: `HIT_FLASH_NANOS` (how long an alien flashes white) is the same for every alien, so it is stored only once.

### Step 3: constants versus variables, initialized in the constructor

Values that never change after creation are marked `final`: `maxHealth`, `speed`, `earthLine` and `screenRight` are set once in the constructor and can never be reassigned. Values that change during play, such as `health`, `frozen` or `shootTimer`, stay non-final. The constructor is the only place where all fields receive their first value, so an alien can never exist in a half-initialized state.

`src/holdtheorbit/entities/Alien.java` (lines 16–49)

```java
public abstract class Alien extends Entity implements Movable, Destructible, Shooter {

    
    private int health;
    private static final long HIT_FLASH_NANOS = 90_000_000L;
    private long flashUntil;
    private final int maxHealth;
    private final double speed;
    private final int earthLine;
    private final int screenRight;
    private boolean reachedEarth;
    private boolean frozen;

    private boolean canShoot;
    private BufferedImage[] boltFrames;
    private int screenWidth;
    private int shootTimer;
    private int shootInterval;
    private final List<EnemyProjectile> pendingShots;

    
    public Alien(double x, double y, int width, int height,
                 int health, double speed, int earthLine, int screenRight) {
        super(x, y, width, height);
        this.health = health;
        this.maxHealth = health;
        this.speed = speed;
        this.earthLine = earthLine;
        this.screenRight = screenRight;
        this.reachedEarth = false;
        this.frozen = false;
        this.canShoot = false;
        this.pendingShots = new ArrayList<>();
    }
```

*Figure 3. Alien: static constant, final per-object constants and changing variables, all private and set in the constructor.*

#### Why we did this

If every class could write any field of any other class, one wrong line anywhere could, for example, give the ship negative health or move an alien off the screen. By hiding the data, each class is the only one responsible for its own state, so bugs stay local and the inside of a class can be changed without breaking other code.

> **From the creator programmer’s view.** I can rename a field, change how position is stored (we use a Vector2D) or add a new field, and no other class needs to change, because nothing outside the class can see those details.

> **From the user programmer’s view.** I only need to know the public methods such as getX(), isAlive() or takeHit(). I cannot put an object into an invalid state by mistake, because the fields are simply not reachable.

---

## 2. Encapsulation

**Definition.** Encapsulation means putting the data and the methods that work on that data together in one class, and letting the class enforce its own rules. Information hiding is the tool; encapsulation is the result: an object that protects its own consistency.

The clearest example is how the spaceship takes damage. Other classes never write `health` directly. They call `takeHit(damage)`, and the method applies all the rules in the right order: first the shield may absorb the hit, then the short invulnerability time after a previous hit is respected, then health is reduced but never below zero, and finally the ship is marked as destroyed when health reaches zero.

`src/holdtheorbit/entities/Spaceship.java` (lines 188–204)

```java
    @Override
    public void takeHit(int damage) {
        if (shield != null && shield.absorbHit()) {
            return;
        }
        if (invulnTimer > 0) {
            return;
        }
        health -= damage;
        if (health < 0) {
            health = 0;
        }
        invulnTimer = INVULN_FRAMES;
        if (health <= 0) {
            setAlive(false);
        }
    }
```

*Figure 4. Spaceship.takeHit keeps all damage rules in one place.*

The same idea is used in `Shield.absorbHit()`, which counts its own remaining hits, in `Earth.takeHit()`, which guards Earth’s health, and in `Alien.takeHit()`, which also starts the white hit flash.

#### Why we did this

The damage rules are needed by several callers: alien bolts, kamikaze crashes and the boss. If each caller reduced health itself, the shield or invulnerability check would easily be forgotten in one place. With encapsulation the rule is written once and is always applied.

> **From the creator programmer’s view.** When we added the shield, we changed only takeHit. Every place that damages the ship automatically got the new behaviour.

> **From the user programmer’s view.** I call ship.takeHit(1) and trust the ship to do the right thing. I do not need to know that a shield or an invulnerability timer exists.

---

## 3. Inheritance

**Definition.** Inheritance lets a new class (the subclass) be built from an existing class (the superclass) with `extends`. The subclass receives all the superclass’s fields and methods and only adds or changes what is different. It expresses an “is-a” relationship: a KamikazeAlien **is an** Alien, and an Alien **is an** Entity. Because the subclass sees how the superclass works inside, this kind of reuse is also called **white-box reuse**.

<p align="center"><img src="docs/report/diagrams/entities.png" width="90%" alt="Figure 5. The entity hierarchy. Abstract classes are marked «abstract» and their names are in italics."></p>

<p align="center"><em>Figure 5. The entity hierarchy. Abstract classes are marked «abstract» and their names are in italics.</em></p>

`Entity` holds what every object on screen has in common: position, size, alive flag and bounding box. `Alien` adds health, speed, the hit flash, freezing and shooting. Each concrete alien then adds only its own detail: `ArmoredAlien` changes its picture as it loses health, `KamikazeAlien` overrides `moveStep()` to aim at the ship’s height and dive, and `BossAlien` patrols and releases mini-aliens.

`PiercingProjectile` shows a second level of inheritance: it extends `PlayerProjectile`, which extends `Projectile`, which extends `Entity`.

#### A note on abstract classes and constructors

An abstract class such as `Alien` can never be instantiated with `new Alien(...)`, but it still has a constructor. Each subclass constructor calls it with `super(...)` as its first statement, so the shared fields are always initialized in the same way (see line 39 of Figure 3).

#### Why we did this

Five alien types and three projectile types share most of their code. Without inheritance, movement, health, freezing and drawing would be copied into every class, and every bug fix would have to be repeated many times.

> **From the creator programmer’s view.** I write the shared behaviour once, in Entity and Alien. A new alien type needs only one small class with the parts that are really new.

> **From the user programmer’s view.** Every alien answers the same methods (update, render, takeHit, isDestroyed), so I can use any alien type without learning a new interface.

---

## 4. Abstraction

**Definition.** Abstraction means describing **what** something does while hiding **how** it does it. In Java it is expressed with abstract classes (which can mix finished code with abstract methods that subclasses must implement) and interfaces (which list only the methods a class promises to provide).

### Abstract classes

The project has nine abstract classes, among them `Entity`, `Alien`, `Projectile`, `Weapon`, `Upgrade`, `Wave` and `Screen`. Each one fixes the general idea and leaves the details open. For example, `Entity` declares `update()` and `render(Graphics2D g)` as abstract: every object must be able to update and draw itself, but each one does it differently. `Alien` declares `activeAnimation()` as abstract, because only the subclass knows which picture to show.

### Small interfaces

The interfaces are deliberately small. Each one describes a single ability:

`src/holdtheorbit/interfaces/Movable.java` (lines 3–5)

```java
public interface Movable {
    void moveStep();
}
```

*Figure 6a. Movable: anything that moves by itself every frame.*

`src/holdtheorbit/interfaces/Destructible.java` (lines 3–6)

```java
public interface Destructible {
    void takeHit(int damage);
    boolean isDestroyed();
}
```

*Figure 6b. Destructible: anything that can be hit and destroyed.*

`src/holdtheorbit/interfaces/Damaging.java` (lines 3–6)

```java
public interface Damaging {
    int getDamage();
    void onHit();
}
```

*Figure 6c. Damaging: anything that deals damage when it hits.*

Because they are small, a class can pick exactly the abilities it has. Earth can be hit but never moves, so it implements only `Destructible`.

#### Why we did this

The rest of the game can work with general ideas such as “something destructible” or “a screen”, instead of a long list of concrete classes. This keeps coupling low: the code that uses an abstraction does not break when a new concrete class is added.

> **From the creator programmer’s view.** The abstract methods are a checklist. The compiler will not let me create a new alien until I have written activeAnimation(), so nothing can be forgotten.

> **From the user programmer’s view.** I only read the short abstract class or interface to know what I can call. The many concrete classes behind it are not my concern.

---

## 5. Composition

**Definition.** Composition means building an object out of other objects that it holds in its fields. It expresses a “has-a” relationship. The outer object uses its parts only through their public methods, without seeing inside them, so this is also called **black-box reuse**.

<p align="center"><img src="docs/report/diagrams/composition.png" width="90%" alt="Figure 7. The spaceship is composed of a weapon, an optional shield, a projectile manager and an active upgrade."></p>

<p align="center"><em>Figure 7. The spaceship is composed of a weapon, an optional shield, a projectile manager and an active upgrade.</em></p>

`src/holdtheorbit/entities/Spaceship.java` (lines 17–41)

```java
public class Spaceship extends Entity implements Destructible {

    private final InputSource input;
    private final Animation animation;
    private final double speed;
    private final int minY;
    private final int maxY;
    private final int screenWidth;

    private Weapon weapon;
    private final BufferedImage[] boltFrames;
    private final EntityManager<PlayerProjectile> projectiles;
    private int fireRate;
    private int fireCooldown;
    private boolean firingEnabled;
    private boolean spreadEnabled;

    private int health;
    private final int maxHealth;
    private int invulnTimer;
    private static final int INVULN_FRAMES = 45;

    private Shield shield;

    private Upgrade activeUpgrade;
```

*Figure 8. The fields of Spaceship: it has a Weapon, a Shield, an Upgrade and an EntityManager.*

The parts can be swapped while the game is running. When the spread or piercing power-up is collected, the ship simply receives a different `Weapon` object; when the power-up expires, the standard weapon is put back. The shield is attached and later detached in the same way.

`src/holdtheorbit/entities/Spaceship.java` (lines 152–186)

```java
    public void setSpreadEnabled(boolean enabled) {
        if (enabled == spreadEnabled) {
            return;
        }
        spreadEnabled = enabled;
        this.weapon = enabled
            ? new SpreadWeapon(screenWidth, boltFrames)
            : new StandardWeapon(screenWidth, boltFrames);
    }

    public Weapon getWeapon() {
        return weapon;
    }

    public void equipWeapon(Weapon newWeapon) {
        spreadEnabled = false;
        this.weapon = newWeapon;
    }

    public void resetWeapon() {
        spreadEnabled = false;
        this.weapon = new StandardWeapon(screenWidth, boltFrames);
    }

    public void setFireRate(int frames) {
        this.fireRate = frames;
    }

    public void attachShield(Shield shield) {
        this.shield = shield;
    }

    public void detachShield() {
        this.shield = null;
    }
```

*Figure 9. Changing parts at run time: equipWeapon, resetWeapon, attachShield and detachShield.*

The rule system is built the same way: a `Rule` **has** a `Trigger` and an `Effect`, and the `RuleEngine` **has** a list of rules (Section 9).

### Inheritance versus composition

|  | Inheritance (is-a) | Composition (has-a) |
|---|---|---|
| Reuse type | White box: subclass sees the parent’s protected parts | Black box: only the part’s public methods are used |
| When fixed | At compile time | Can change at run time |
| Coupling | Strong: a change in the parent affects every child | Weak: parts can be replaced by any compatible object |
| Used in the game for | Entity → Alien → KamikazeAlien | Spaceship has Weapon, Shield, Upgrade |

We used inheritance only where a true “is-a” relationship exists, and composition for features that can come and go. If weapons had been made with inheritance, we would have needed classes like `SpreadShip`, `PiercingShip` and `ShieldedSpreadShip`, and the ship could not change weapon in the middle of a match.

> **From the creator programmer’s view.** A new weapon type is one new subclass of Weapon. The Spaceship class does not change at all.

> **From the user programmer’s view.** I give the ship any Weapon with equipWeapon(...) and it works, because the ship only depends on the Weapon methods.

---

## 6. Polymorphism

**Definition.** Polymorphism means “many forms”: one name or one piece of code can work with values of different types. Following the classification used in the course, we use four kinds of polymorphism in the project.

### 6a. Overloading (ad hoc polymorphism)

Overloading means two or more methods with the same name but different parameter lists in the same class. The compiler chooses the right one from the arguments at compile time. `Weapon` has two `fire` methods: one fires a single bolt, the other fires a group of bolts.

`src/holdtheorbit/components/Weapon.java` (lines 9–28)

```java
public abstract class Weapon {

    private final int screenWidth;
    private final BufferedImage[] boltFrames;

    public Weapon(int screenWidth, BufferedImage[] boltFrames) {
        this.screenWidth = screenWidth;
        this.boltFrames = boltFrames;
    }

    public PlayerProjectile fire(double x, double y) {
        Animation anim = new Animation(boltFrames, 12);
        return new PlayerProjectile(x, y, 34, 16, anim, screenWidth);
    }

    public abstract List<PlayerProjectile> fire(int spreadCount, double x, double y);

    protected BufferedImage[] getBoltFrames() { return boltFrames; }
    protected int getScreenWidth() { return screenWidth; }
}
```

*Figure 10. Two overloaded fire methods in Weapon.*

`src/holdtheorbit/entities/Spaceship.java` (lines 109–127)

```java
    private void handleFiring() {
        if (!firingEnabled) {
            return;
        }
        if (fireCooldown > 0) {
            fireCooldown--;
            return;
        }
        double muzzleX = getX() + getWidth();
        double muzzleY = getY() + getHeight() / 2.0 - 8;
        if (spreadEnabled) {
            for (PlayerProjectile shot : weapon.fire(3, muzzleX, muzzleY)) {
                projectiles.add(shot);
            }
        } else {
            projectiles.add(weapon.fire(muzzleX, muzzleY));
        }
        fireCooldown = fireRate;
    }
```

*Figure 11. The ship calls fire(3, x, y) or fire(x, y) depending on whether the spread shot is active.*

Constructors can be overloaded in the same way. `GameException` has two constructors, one that takes only a message and one that also takes the original cause (Figure 18a).

### 6b. Coercion

Coercion is an automatic conversion of a value from one type to another so that an operation can work. In `Alien.getHealthRatio()` the integer health is converted to `double` before the division, so the result is a fraction such as 0.33 and not the integer 0. `ArmoredAlien` uses that fraction to pick the right damaged picture, and the result is converted back to `int` to use it as an array index.

`src/holdtheorbit/entities/Alien.java` (lines 161–166)

```java
    protected double getHealthRatio() { return (double) health / maxHealth; }
    protected double getSpeedValue() { return speed; }
    protected int getScreenRight() { return screenRight; }

    public boolean isBoss() { return false; }
    public boolean dropsPickup() { return false; }
```

*Figure 12a. Integer health coerced to double in getHealthRatio().*

`src/holdtheorbit/entities/ArmoredAlien.java` (lines 30–37)

```java
    @Override
    protected Animation activeAnimation() {
        double ratio = getHealthRatio();
        int index = (int) ((1.0 - ratio) * states.length);
        if (index < 0) { index = 0; }
        if (index >= states.length) { index = states.length - 1; }
        return states[index];
    }
```

*Figure 12b. ArmoredAlien converts the ratio into an index of its damage pictures.*

### 6c. Parametric polymorphism (generics)

Parametric polymorphism means writing one piece of code with a **type parameter** that is filled in later. `EntityManager<T extends Entity>` stores, updates, draws and removes any kind of entity. The game uses it four times, as `EntityManager<Alien>`, `EntityManager<PlayerProjectile>`, `EntityManager<EnemyProjectile>` and `EntityManager<PowerUp>`. The bound `T extends Entity` guarantees that `update()`, `render()` and `isAlive()` exist, and the compiler prevents, for example, adding an alien to the list of bolts.

`src/holdtheorbit/util/EntityManager.java` (lines 10–37)

```java
public class EntityManager<T extends Entity> {

    private final List<T> entities;

    public EntityManager() {
        this.entities = new ArrayList<>();
    }

    public void add(T entity) {
        entities.add(entity);
    }

    public void updateAll() {
        Iterator<T> it = entities.iterator();
        while (it.hasNext()) {
            T entity = it.next();
            entity.update();
            if (!entity.isAlive()) {
                it.remove();
            }
        }
    }

    public void renderAll(Graphics2D g) {
        for (T entity : entities) {
            entity.render(g);
        }
    }
```

*Figure 13. One generic class manages every list of entities.*

### 6d. Inclusion polymorphism (subtyping and dynamic binding)

**Overriding** is the tool behind it: a subclass writes its own version of an inherited method with the same signature, marked with `@Override`. Unlike overloading, which is resolved by the compiler, an overridden method is chosen while the program runs.

Inclusion polymorphism means that an object of a subclass can be used wherever its superclass is expected, and the method that actually runs is chosen at run time from the real type of the object (**dynamic binding**). We use it in three ways.

**The game loop through base references.** In Figure 13, `entity.update()` is called on a reference of type `T`. For a kamikaze it runs the diving movement, for a boss the patrol, for a bolt the straight flight. The loop never asks which type it has.

**Collisions through interfaces, without checking types.** `CollisionManager` works only with the general types. It asks the bolt `canHit(alien)`, applies `getDamage()` and then calls `onHitTarget(alien)`. A normal bolt disappears on the first hit; a piercing bolt overrides these two methods to pass through up to three aliens. No `instanceof` or `getClass()` check (run-time type identification) is needed.

`src/holdtheorbit/combat/CollisionManager.java` (lines 11–37)

```java
    public static int resolve(EntityManager<PlayerProjectile> projectiles,
                              EntityManager<Alien> aliens) {
        int destroyed = 0;

        for (PlayerProjectile bolt : projectiles.getEntities()) {
            if (!bolt.isAlive()) {
                continue;
            }
            for (Alien alien : aliens.getEntities()) {
                if (!alien.isAlive()) {
                    continue;
                }
                if (bolt.canHit(alien)
                        && bolt.getBounds().intersects(alien.getBounds())) {
                    alien.takeHit(bolt.getDamage());
                    bolt.onHitTarget(alien);
                    if (alien.isDestroyed()) {
                        destroyed++;
                    }
                    if (!bolt.isAlive()) {
                        break;
                    }
                }
            }
        }
        return destroyed;
    }
```

*Figure 14. Collision resolution uses only general methods.*

`src/holdtheorbit/entities/PiercingProjectile.java` (lines 20–32)

```java
    @Override
    public boolean canHit(Entity target) {
        return !alreadyHit.contains(target);
    }

    @Override
    public void onHitTarget(Entity target) {
        alreadyHit.add(target);
        piercesLeft--;
        if (piercesLeft <= 0) {
            onHit();
        }
    }
```

*Figure 15. PiercingProjectile overrides the two hooks.*

**Overridable hooks.** `Alien` defines small methods with a default answer, for example `dropsPickup()` returns false. `BossAlien` overrides it to return true, so the game screen drops a power-up when the boss falls without ever testing whether the alien is a boss. The rule engine works the same way: `Trigger.streakTarget()` returns -1 by default and `KillStreakTrigger` overrides it (Section 9).

#### Why we did this

Polymorphism is what lets us add a new alien, bolt or rule without touching the code that drives them. The loop, the collision code and the rule engine are written once against general types and keep working for every new subclass.

> **From the creator programmer’s view.** When I add a new type, I override the methods that are different. I never have to search the code for long if/else chains on types.

> **From the user programmer’s view.** I call one method name and the object does the right thing for its own type.

---

## 7. Subtyping and Multityping

**Subtyping** means that a type S is a subtype of T when an S can be used anywhere a T is expected. In Java a class is a subtype of its superclass and of every interface it implements. For example, in `GameScreen` the line `Weapon weapon = new StandardWeapon(width, boltFrames);` stores a StandardWeapon in a variable of the general type Weapon.

**Multityping** means one object belongs to several types at the same time. Java allows only one superclass, but a class may implement many interfaces. An `Alien` is at the same time an `Entity`, a `Movable`, a `Destructible` and a `Shooter`. A `BossAlien` is also a `MiniSpawner`. A `Projectile` is an `Entity`, a `Movable` and a `Damaging`.

<p align="center"><img src="docs/report/diagrams/interfaces.png" width="90%" alt="Figure 16. Interfaces give one class several types."></p>

<p align="center"><em>Figure 16. Interfaces give one class several types.</em></p>

Each part of the program sees only the type it needs. The collision code sees the alien as something `Destructible`, the movement code sees it as `Movable`, and the drawing code sees it as an `Entity`.

#### Why we did this

Multityping gives the benefits of multiple inheritance without its problems: a class can have several roles, but there is still only one chain of inherited code. It also lets unrelated classes share a role, as the Spaceship, the aliens and Earth all being `Destructible`.

> **From the creator programmer’s view.** I give a class a new ability by adding one interface to its implements list, without changing the class hierarchy.

> **From the user programmer’s view.** I write methods that accept the smallest type I need, such as Destructible, so they work with every class that has that ability.

---

## 8. Exception Handling

**Definition.** An exception is an object that represents an error. It is thrown where the problem is detected and caught where the program knows how to react. A **checked exception** (a subclass of `Exception` but not of `RuntimeException`) must be either caught or declared with `throws`, so the compiler makes sure it is not ignored.

We created our own small hierarchy of checked exceptions. `GameException` is the common parent, and two specific exceptions describe the two kinds of problems the game can meet.

<p align="center"><img src="docs/report/diagrams/exceptions.png" width="90%" alt="Figure 17. Our exception hierarchy and which class throws each exception."></p>

<p align="center"><em>Figure 17. Our exception hierarchy and which class throws each exception.</em></p>

`src/holdtheorbit/exceptions/GameException.java` (lines 3–12)

```java
public class GameException extends Exception {

    public GameException(String message) {
        super(message);
    }

    public GameException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

*Figure 18a. GameException, the common parent.*

`src/holdtheorbit/exceptions/AssetLoadException.java` (lines 3–8)

```java
public class AssetLoadException extends GameException {

    public AssetLoadException(String message, Throwable cause) {
        super(message, cause);
    }
}
```

*Figure 18b. AssetLoadException keeps the original cause.*

**AssetLoadException.** `ResourceLoader.loadImage` throws it when an image file is missing or cannot be read. The low-level `IOException` is wrapped as the **cause**, so the original error is not lost. `Main` catches it and prints a clear message instead of crashing with a stack trace.

`src/holdtheorbit/util/ResourceLoader.java` (lines 15–30)

```java
    public static BufferedImage loadImage(String path) throws AssetLoadException {
        File file = new File(path);
        if (!file.exists()) {
            throw new AssetLoadException(
                "Asset not found: " + file.getAbsolutePath(), null);
        }
        try {
            BufferedImage image = ImageIO.read(file);
            if (image == null) {
                throw new AssetLoadException("Not a readable image: " + path, null);
            }
            return image;
        } catch (IOException e) {
            throw new AssetLoadException("Failed to read image: " + path, e);
        }
    }
```

*Figure 19. Throwing AssetLoadException and wrapping the IOException.*

`src/holdtheorbit/Main.java` (lines 10–20)

```java

    public static void main(String[] args) {
        try {
            BufferedImage background = ResourceLoader.loadImage("resources/background.png");
            Game game = new Game(background);
            game.start();
        } catch (AssetLoadException e) {
            System.err.println("Failed to load game assets: " + e.getMessage());
        }
    }
}
```

*Figure 20. Main catches the exception at the top level.*

**InvalidRuleException.** `RuleEngine.addRule` throws it when the player tries to add a rule that already exists. The rule builder screen catches it and shows the message to the player (Figure 21).

We also handle library exceptions where they happen. `SoundManager` catches the audio exceptions separately so that a missing sound card (for example on a virtual machine) only disables the music and the game keeps running (Figure 27).

#### Why we did this

Because the exceptions are checked, the compiler forces every caller of `loadImage` and `addRule` to decide what to do with a failure. The common parent lets us catch all game errors in one place when needed, while the specific subclasses let us react differently to each problem.

> **From the creator programmer’s view.** I report a problem by throwing a meaningful exception with a clear message, and I keep the original cause for debugging.

> **From the user programmer’s view.** The method signature tells me exactly which error can happen, and the compiler reminds me to handle it.

---

## 9. Rule Customizability and the Open/Closed Principle

**Definition.** The Open/Closed principle says that a module should be **open for extension** but **closed for modification**: new behaviour is added by writing new classes, not by editing code that already works.

<p align="center"><img src="docs/report/rule-builder.jpg" width="75%" alt="Figure 21. The rule builder screen: the player joins a condition with an action."></p>

<p align="center"><em>Figure 21. The rule builder screen: the player joins a condition with an action.</em></p>

In the rule builder the player chooses up to three rules. Each rule joins one **condition** (kill streak, low health, an alien crossing the middle of the screen, a boss on screen) with one **action** (shield, heal, freeze all aliens for 5 seconds, destroy all aliens, spawn a boss). In the code a condition is a `Trigger` and an action is an `Effect`. Both are small interfaces, which is the **Strategy** pattern: each class is one interchangeable strategy.

`src/holdtheorbit/rules/Trigger.java` (lines 3–11)

```java
public interface Trigger {
    boolean isMet(GameState state);

    String getName();

    default int streakTarget() {
        return -1;
    }
}
```

*Figure 22a. The Trigger interface with a default method.*

`src/holdtheorbit/rules/Effect.java` (lines 3–7)

```java
public interface Effect {
    void apply(GameContext context);

    String getName();
}
```

*Figure 22b. The Effect interface.*

<p align="center"><img src="docs/report/diagrams/rules.png" width="90%" alt="Figure 23. The rule system: the engine depends only on the two interfaces."></p>

<p align="center"><em>Figure 23. The rule system: the engine depends only on the two interfaces.</em></p>

The `RuleEngine` keeps the list of rules and evaluates them every frame. It only knows the `Trigger` and `Effect` interfaces, never the concrete classes. To add a new condition, we write one new class that implements `Trigger`; the engine does not change.

`src/holdtheorbit/rules/RuleEngine.java` (lines 16–30)

```java
    public void addRule(Rule rule) throws InvalidRuleException {
        for (Rule existing : rules) {
            if (existing.sameAs(rule)) {
                throw new InvalidRuleException(
                    "Duplicate rule: that trigger and effect pair is already set.");
            }
        }
        rules.add(rule);
    }

    public void evaluateAll(GameState state, GameContext context) {
        for (Rule rule : rules) {
            rule.evaluate(state, context);
        }
    }
```

*Figure 24. The rule engine refuses duplicates and evaluates every rule through the interfaces.*

Earlier versions asked `getClass()` to find the kill-streak rule. This was replaced by the default method `streakTarget()`, which returns -1 unless a trigger overrides it, as `KillStreakTrigger` does. The engine now asks the object instead of checking its type.

### GameState versus GameContext

The two sides of a rule receive different objects on purpose. Triggers only need to **read** the situation, so they receive a `GameState`: an immutable snapshot whose fields are all `private final` with getters only. A trigger therefore cannot change the game by mistake. Effects need to **act**, so they receive a `GameContext`, which offers only a few safe commands such as `freezeAllAliens()`, `healPlayer(n)` and `grantShield(n)` (a small Facade).

`src/holdtheorbit/rules/GameState.java` (lines 3–31)

```java
public class GameState {

    private final int killStreak;
    private final int playerHealth;
    private final int playerMaxHealth;
    private final boolean bossActive;
    private final int aliensOnScreen;
    private final double nearestAlienX;
    private final int screenWidth;

    public GameState(int killStreak, int playerHealth, int playerMaxHealth,
                     boolean bossActive, int aliensOnScreen,
                     double nearestAlienX, int screenWidth) {
        this.killStreak = killStreak;
        this.playerHealth = playerHealth;
        this.playerMaxHealth = playerMaxHealth;
        this.bossActive = bossActive;
        this.aliensOnScreen = aliensOnScreen;
        this.nearestAlienX = nearestAlienX;
        this.screenWidth = screenWidth;
    }

    public int getKillStreak()       { return killStreak; }
    public int getPlayerHealth()     { return playerHealth; }
    public int getPlayerMaxHealth()  { return playerMaxHealth; }
    public boolean isBossActive()    { return bossActive; }
    public int getAliensOnScreen()   { return aliensOnScreen; }
    public double getNearestAlienX() { return nearestAlienX; }
    public int getScreenWidth()      { return screenWidth; }
```

*Figure 25a. GameState is an immutable snapshot.*

### Adaptive difficulty

The difficulty is customized automatically as well. After each wave `DifficultyController` looks at how fast the wave was cleared and how much health the player kept, and moves the level between 1 and 12. From that level it builds an immutable `WaveParameters` object (number of enemies, speed, chance of armored and kamikaze aliens) that the next wave uses.

`src/holdtheorbit/waves/DifficultyController.java` (lines 16–35)

```java
    public void recordWaveResult(int framesToClear, double healthRatio) {
        double delta = 0;

        if (framesToClear <= FAST_CLEAR) {
            delta += 1.0;
        } else if (framesToClear >= SLOW_CLEAR) {
            delta -= 0.4;
        } else {
            delta += 0.3;
        }

        if (healthRatio >= 0.99) {
            delta += 0.6;
        } else if (healthRatio <= 0.34) {
            delta -= 0.8;
        }

        level += delta;
        clamp();
    }
```

*Figure 25b. The difficulty level adapts after every wave.*

> **From the creator programmer’s view.** A new condition or action is one new class plus one entry in the rule catalog. RuleEngine, Rule and GameScreen stay closed for modification.

> **From the user programmer’s view.** I build rules from ready-made parts and the engine refuses invalid combinations with a clear message.

---

## 10. File I/O: High Scores

The top five scores are kept between sessions in the text file `resources/highscores.txt`. `HighScoreStore` reads the file when the game starts and writes it again whenever a new score qualifies. Each line is turned into a `ScoreEntry` object (name, score, wave), and `ScoreEntry` knows how to convert itself to and from a line of text.

`src/holdtheorbit/score/HighScoreStore.java` (lines 26–58)

```java
    private void load() {
        entries.clear();
        File file = new File(filePath);
        if (!file.exists()) {
            return;
        }
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) {
                    continue;
                }
                ScoreEntry entry = ScoreEntry.fromLine(line);
                if (entry != null) {
                    entries.add(entry);
                }
            }
        } catch (IOException e) {
            System.err.println("High scores could not be read: " + e.getMessage());
        }
        sortAndTrim();
    }

    private void save() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (ScoreEntry entry : entries) {
                writer.write(entry.toLine());
                writer.newLine();
            }
        } catch (IOException e) {
            System.err.println("High scores could not be saved: " + e.getMessage());
        }
    }
```

*Figure 26. Loading and saving with try-with-resources, sorting with an anonymous Comparator.*

The readers and writers are opened in a **try-with-resources** statement, so the file is always closed, even if an error happens in the middle. If the file does not exist yet, the list simply starts empty. Sorting uses an anonymous class that implements `Comparator<ScoreEntry>`, another example of an interface used to plug in behaviour.

### Why a text file and not a database

The topics proposed for the course keep their data in a local SQL database (SQL Server or SQLite). Our game only needs to keep five records of three values each (name, score and wave). They are read once when the game starts and written again only when a new score enters the top five. For this amount of data a text file is enough: it needs no database driver or server, so the game stays free of external libraries and runs anywhere with only a JDK. Because all file handling is inside `HighScoreStore`, moving to SQLite through JDBC later would change only this one class. The game screen would still call the same `qualifies(score)` and `addScore(entry)` methods.

If reading or writing fails, the `IOException` is caught and a short message is written to the error output (`System.err`). The game keeps running with the scores it already has, because a missing high-score file should never stop a match.

> **From the creator programmer’s view.** All file handling is in one class. The file format could change (for example to CSV) without touching the game screen.

> **From the user programmer’s view.** I call qualifies(score) and addScore(entry). Saving happens automatically.

---

## 11. Sound

`SoundManager` plays the background music in a loop with the Java Sound API (`AudioSystem` and `Clip`). Every step that can fail is protected, and each kind of failure gets its own message: a missing file, an unsupported format, or no audio device at all.

`src/holdtheorbit/audio/SoundManager.java` (lines 16–36)

```java
    public void playMusicLoop(String path) {
        try {
            File file = new File(path);
            if (!file.exists()) {
                System.err.println("MUSIC: not found " + file.getAbsolutePath());
                return;
            }
            AudioInputStream stream = AudioSystem.getAudioInputStream(file);
            musicClip = AudioSystem.getClip();
            musicClip.open(stream);
            musicClip.loop(Clip.LOOP_CONTINUOUSLY);
            musicClip.start();
        } catch (UnsupportedAudioFileException e) {
            System.err.println("MUSIC: unsupported format (WAV only): " + e.getMessage());
        } catch (IOException e) {
            System.err.println("MUSIC: couldn't read file: " + e.getMessage());
        } catch (LineUnavailableException | IllegalArgumentException | SecurityException e) {
            // No sound device (e.g. WSL or a headless machine): play without music.
            System.err.println("MUSIC: no audio device, playing without sound: " + e.getMessage());
            musicClip = null;
        }
```

*Figure 27. Separate catch blocks for each audio problem; the game continues without music.*

The multi-catch clause on line 32 groups three exceptions that need the same reaction. This was added after we found that, on a machine without a sound device, `AudioSystem.getClip()` throws an `IllegalArgumentException` that stopped the game. Now the game simply plays without sound.

> **From the creator programmer’s view.** Audio problems are contained inside one class and can never crash the game.

> **From the user programmer’s view.** I call playMusicLoop(path) and do not need to know anything about audio devices or formats.

---

## 12. Concurrency: the Game Loop

**Definition.** Concurrency means that more than one sequence of instructions (thread) runs at the same time. In Java a task to run on its own thread is described by the interface `Runnable`, whose single method is `run()`.

`GameLoop` implements `Runnable` and runs on its own thread named “GameLoop”, separate from the Swing event thread that handles drawing and the keyboard. It uses a **fixed time step**: the game logic always advances in steps of exactly 1/60 of a second of real time. If drawing is slow and one frame takes longer, the loop runs the missed logic steps (at most five) before drawing again, so aliens and bolts keep the same real speed on fast and slow computers.

`src/holdtheorbit/core/GameLoop.java` (lines 29–67)

```java
    @Override
    public void run() {
        // Fixed time step: the game logic always advances in steps of exactly
        // 1/60 s of REAL time. If drawing is slow (e.g. WSL) and a frame took
        // longer, we run the missed steps before drawing again, so aliens and
        // bullets keep the same real speed instead of moving in slow motion.
        final long frameTimeNanos = 1_000_000_000L / targetFps;
        final int maxCatchUpSteps = 5;
        long previous = System.nanoTime();
        long lag = 0;
        while (running) {
            long now = System.nanoTime();
            lag += now - previous;
            previous = now;

            int steps = 0;
            while (lag >= frameTimeNanos && steps < maxCatchUpSteps) {
                panel.updateGame();
                lag -= frameTimeNanos;
                steps++;
            }
            if (steps == maxCatchUpSteps) {
                lag = 0; // far behind (e.g. window dragged): don't race to catch up
            }
            panel.repaint();

            long sleepNanos = frameTimeNanos - (System.nanoTime() - previous) - lag;
            if (sleepNanos > 0) {
                try {
                    Thread.sleep(sleepNanos / 1_000_000L,
                                 (int) (sleepNanos % 1_000_000L));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    running = false;
                }
            }
        }
    }
}
```

*Figure 28. The fixed-time-step game loop running on its own thread.*

When the thread is interrupted, the loop restores the interrupt flag and stops cleanly instead of ignoring the signal.

> **From the creator programmer’s view.** Timing is in one class. The game objects only implement update() and never deal with threads or clocks.

> **From the user programmer’s view.** I call start() and stop(). The game runs at the same speed everywhere.

---

## 13. Graphical User Interface

The interface is built with Swing. `Game` creates a `JFrame` that holds one `GamePanel`, a `JPanel` that draws everything with `Graphics2D` and receives the keyboard events. The window scales to fit smaller screens.

The three screens (main menu, rule builder and game) extend the abstract class `Screen`, and `ScreenManager` forwards update, render, mouse and key calls to whichever screen is active. Switching screens means only replacing the active `Screen` object, which is the **State** pattern. `ScreenFactory` creates the screens and loads their images once (**Factory** pattern), and `EnemyFactory` creates the aliens for each wave.

<p align="center"><img src="docs/report/menu.jpg" width="75%" alt="Figure 29. Main menu."></p>

<p align="center"><em>Figure 29. Main menu.</em></p>

<p align="center"><img src="docs/report/battle.jpg" width="75%" alt="Figure 30. A boss wave with armored, kamikaze and mini aliens."></p>

<p align="center"><em>Figure 30. A boss wave with armored, kamikaze and mini aliens.</em></p>

Visual feedback was added to make the game easier to read: aliens flash white for a moment when they are hit (the white version of each picture is created once and cached), and the screen shakes briefly when an alien reaches Earth.

<p align="center"><img src="docs/report/game-over.jpg" width="75%" alt="Figure 31. Game over with name entry for the top-5 leaderboard."></p>

<p align="center"><em>Figure 31. Game over with name entry for the top-5 leaderboard.</em></p>

---

## 14. Unit Testing

**Definition.** A unit test is a small piece of code that calls one class and checks that the result is what we expect. If a later change breaks the class, the test fails at once, before anyone plays the game.

The project uses no external libraries, so instead of a test framework we wrote a small one ourselves in the folder `test/`. The abstract class `TestCase` holds the shared logic: it runs a test, counts the checks and collects the failures. Each test group is a subclass that only implements `getName()` and `run()`. This is the same **Template Method** idea used in the game: the parent controls the steps and each child fills in the details. `TestRunner` keeps all groups in one array of type `TestCase` and calls `execute()` on each of them, which is inclusion polymorphism again.

`test/holdtheorbit/tests/RuleTest.java` (lines 9–49)

```java
public class RuleTest extends TestCase {

    /** Test double: an Effect that only counts how often it was applied. */
    private static class CountingEffect implements Effect {
        private int applied;

        @Override
        public void apply(GameContext context) {
            applied++;
        }

        @Override
        public String getName() {
            return "Count";
        }
    }

    @Override
    public String getName() {
        return "A one-shot rule fires once and re-arms";
    }

    private static GameState health(int h) {
        return new GameState(0, h, 5, false, 0, 0, 1280);
    }

    @Override
    protected void run() {
        CountingEffect effect = new CountingEffect();
        Rule rule = new Rule(new LowHealthTrigger(2), effect, true);

        rule.evaluate(health(5), null);
        checkEquals(0, effect.applied, "nothing happens while the condition is false");
        rule.evaluate(health(2), null);
        checkEquals(1, effect.applied, "the effect runs when the condition becomes true");
        rule.evaluate(health(1), null);
        checkEquals(1, effect.applied, "a one-shot rule does not fire again while still true");
        rule.evaluate(health(4), null);
        rule.evaluate(health(2), null);
        checkEquals(2, effect.applied, "the rule re-arms after the condition was false");
    }
```

*Figure 32. RuleTest replaces the real effect with a small test class that implements Effect.*

Figure 32 shows why the interfaces from Section 9 also help testing. `Rule` depends only on the `Effect` interface, so the test gives it a `CountingEffect` that just counts how often it was applied. The test does not need a spaceship, aliens or a window. It checks that a one-shot rule fires once, does not fire again while the condition stays true, and fires again after the condition was false.

| Test group | What it checks |
|---|---|
| ShieldTest | A shield absorbs exactly its number of hits and then stops. |
| TriggerTest | Kill streak and low health triggers read the GameState correctly. |
| RuleTest | A one-shot rule fires once and re-arms (Figure 32). |
| RuleEngineTest | A duplicate rule throws InvalidRuleException and is not added. |
| ScoreEntryTest | A score is written to a line of text and read back; broken lines are ignored. |
| HighScoreStoreTest | Only the top five scores are kept, in order, and they survive saving and loading. |
| DifficultyControllerTest | The level goes up after an easy wave and always stays between 1 and 12. |
| ResourceLoaderTest | A missing image throws our own checked AssetLoadException. |

The tests are run from the project folder with:

```bash
javac -d out $(find src test -name "*.java")
java -cp out holdtheorbit.tests.TestRunner
```

All 8 test groups pass, with 42 checks in total. The runner ends with exit code 1 if any check fails, so it can also be used in an automatic build.

> **From the creator programmer’s view.** When I change the rule engine or the high-score file, I run the tests and know at once if something broke.

> **From the user programmer’s view.** The tests also show how each class is meant to be used, with short and readable examples.

---

## UML Diagrams

This chapter contains the two diagrams required by the project task, the **class diagram** (Figures 33a and 33b) and the **activity diagram** (Figure 34). Each one is followed by an explanation of why we used each relationship, multiplicity and branch. After them comes the link between the class diagram and the Java code, then a sequence diagram and a state diagram. Smaller diagrams of the other structures are in the sections that discuss them (Figures 5, 7, 16, 17 and 23). All diagrams use the standard UML notation from the course.

### Class diagram with members

The class diagram shows the core classes in full UML notation: each class has a compartment for attributes and one for methods, with their types and visibility (`+` public, `-` private, `#` protected). Static (class) attributes are underlined and abstract classes and methods are in italics.

<p align="center"><img src="docs/report/diagrams/uml_members1.png" width="90%" alt="Figure 33a. The entity hierarchy with attributes, methods and visibility."></p>

<p align="center"><em>Figure 33a. The entity hierarchy with attributes, methods and visibility.</em></p>

<p align="center"><img src="docs/report/diagrams/uml_members2.png" width="90%" alt="Figure 33b. The spaceship with its weapon (composition) and shield (aggregation)."></p>

<p align="center"><em>Figure 33b. The spaceship with its weapon (composition) and shield (aggregation).</em></p>

#### Explanation of the class diagram

- **Entity is abstract** (italic name) because a plain “entity” never appears in the game: every object on screen is a concrete ship, alien, bolt or power-up. The position, size and alive flag are the same for all of them, so they are written once in Entity. `update()` and `render()` are abstract because every kind of object moves and draws itself differently.
- **Generalization (hollow triangle)** from Alien and Spaceship to Entity, because each of them **is an** Entity. This lets the game loop and the generic `EntityManager` handle every object through the Entity type.
- **Alien is abstract too.** All aliens share health, speed, freezing and taking hits, but each alien type has its own picture, so `activeAnimation()` is abstract. KamikazeAlien and BossAlien extend Alien and override only what is different: the kamikaze overrides `moveStep()` to dive at the ship, and the boss overrides `dropsPickup()` to drop a power-up.
- **Visibility.** Every attribute is private (`-`), so other classes cannot change an object’s state directly (information hiding). Methods that other classes call are public (`+`). Helpers that only subclasses need, such as `move()`, `setAlive()` and `getHealthRatio()`, are protected (`#`). `handleFiring()` is private because it is an internal step of `Spaceship.update()`.
- **Static and read-only attributes.** Underlined attributes such as `HIT_FLASH_NANOS`, `INVULN_FRAMES` and `BOSS_HEALTH` are constants shared by every object of the class. Attributes marked `{readOnly}`, such as `maxHealth` and `width`, are set once in the constructor and never change.
- **Spaceship to Weapon: composition, multiplicity 1 to 1.** A ship always has exactly one weapon (standard, spread or piercing), and the weapon is used only by that ship. When a power-up ends, `resetWeapon()` gives the ship a new standard weapon, so the field is never empty. The weapon is part of the ship, so the strong form (filled diamond) fits.
- **Spaceship to Shield: aggregation, multiplicity 1 to 0..1.** A shield is attached by a power-up or a rule and removed when its hits are used up, and the ship goes on without it. The weaker form (hollow diamond) and the multiplicity 0..1 show that the part is optional.
- **Overloading** is visible in Weapon: two operations named `fire` with different parameters. One fires a single bolt and the other fires a spread of `n` bolts.

### Activity diagram

The activity diagram models the most important process of the program: what happens in **one update step** of the game screen. The game loop calls `GameScreen.update()` 60 times per second, and after each step `GamePanel` repaints the window.

<p align="center"><img src="docs/report/diagrams/activity.png" width="90%" alt="Figure 34. Activity diagram of one update step of the game screen."></p>

<p align="center"><em>Figure 34. Activity diagram of one update step of the game screen.</em></p>

#### Explanation of the activity diagram

- **Initial node and the first decision.** If the game is over or paused, the flow goes straight to an activity final node and nothing changes in that frame. This is how pausing freezes the game while the loop thread keeps running.
- **The order of the actions matters.** The ship, bolts and aliens move first, so the collision checks use the new positions. Collisions come before the rule engine, so the rules see this frame’s kill streak and health. The Earth check comes last, after the aliens have moved.
- **Decisions and guards.** Each decision (diamond) has exactly two outgoing flows with opposite guards in square brackets, `[yes]` and `[no]`, so exactly one path is taken. “wave cleared?” sends the ship’s health ratio to the `DifficultyController`, which makes the next wave easier or harder (adaptive difficulty), and heals the ship by 2. “kills > 0?” adds the kills to the score and kill streak only when something was destroyed.
- **Merge nodes.** After each optional action the two paths join again in a merge node (the small diamond), because the rest of the step is the same in both cases.
- **Two ways to lose.** The ship and Earth have separate health, so there are two decisions that lead to game over. Both call the same method, `triggerGameOver()`, which also opens the name entry if the score is in the top five. The step then finishes, and from the next frame the first decision ends the activity at once.
- **Object-oriented view.** The actions are calls to objects with one clear job each: `WaveManager`, `CollisionManager`, `PlayerHitManager`, `RuleEngine` and `Earth`. The game screen only decides the order, so the diagram stays short even though the game has many features.

### From the class diagram to the Java code

The project task asks for the code of the classes in the class diagram and for an explanation of how the model and the code are connected. The table shows how each UML element is written in Java.

| UML element | Java code | Example in Hold the Orbit |
|---|---|---|
| Class box | a class in its own `.java` file | `Spaceship.java` |
| Italic class name | `abstract class` | `public abstract class Alien` |
| Italic method | abstract method without a body | `protected abstract Animation activeAnimation();` |
| `-` / `#` / `+` | `private` / `protected` / `public` | `private int health;` |
| Underlined attribute | `static` field | `private static final int INVULN_FRAMES = 45;` |
| `{readOnly}` attribute | `final` field set in the constructor | `private final int maxHealth;` |
| Solid line, hollow triangle | `extends` | `class KamikazeAlien extends Alien` |
| Dashed line, hollow triangle | `implements` | `class Alien extends Entity implements Movable, Destructible, Shooter` |
| Filled diamond, multiplicity 1 | a field that always holds an object | `private Weapon weapon;` (never null) |
| Hollow diamond, multiplicity 0..1 | a field that may be `null`, with methods to set and clear it | `private Shield shield;` with `attachShield()` and `detachShield()` |
| Two operations with the same name | overloaded methods | `fire(x, y)` and `fire(n, x, y)` in Weapon |
| Dashed arrow (dependency) | a method that uses or throws the other type | `ResourceLoader` throws `AssetLoadException` |

The code of every class in Figures 33a and 33b appears in this report: Entity in Figure 2, Alien in Figure 3, Spaceship in Figures 8 and 9, and Weapon in Figure 10. The three remaining classes are shown below. Each attribute and operation of the diagram appears in the code with the same name, type and visibility, and the full code of every class is in the `src` folder of the submitted project.

`src/holdtheorbit/entities/KamikazeAlien.java` (lines 5–43)

```java
public class KamikazeAlien extends Alien {

    private static final double TURN_SPEED = 1.6;
    private static final double DIVE_DISTANCE = 450;
    private static final double DIVE_BOOST = 1.9;

    private final Animation animation;
    private final Entity target;

    public KamikazeAlien(double x, double y, int width, int height,
                         Animation animation, double speed, int earthLine,
                         int screenRight, Entity target) {
        super(x, y, width, height, 1, speed, earthLine, screenRight);
        this.animation = animation;
        this.target = target;
    }

    @Override
    public void moveStep() {
        if (isFrozen()) {
            super.moveStep();
            return;
        }
        double myCenter = getY() + getHeight() / 2.0;
        double targetCenter = target.getY() + target.getHeight() / 2.0;
        double dy = targetCenter - myCenter;
        if (dy > TURN_SPEED)       { dy = TURN_SPEED; }
        else if (dy < -TURN_SPEED) { dy = -TURN_SPEED; }

        boolean diving = getX() - (target.getX() + target.getWidth()) < DIVE_DISTANCE;
        double dx = diving ? getSpeedValue() * DIVE_BOOST : getSpeedValue();
        move(-dx, dy);
    }

    @Override
    protected Animation activeAnimation() {
        return animation;
    }
}
```

*Figure 35. KamikazeAlien overrides moveStep() and implements activeAnimation().*

`src/holdtheorbit/entities/BossAlien.java` (lines 10–27)

```java
public class BossAlien extends Alien implements MiniSpawner {

    private final Animation animation;
    private final List<Alien> pendingChildren;

    private final double patrolCenterY;
    private final double patrolRange;
    private double phase;

    private final double holdX;
    private boolean arrived;

    private final MiniFactory miniFactory;
    private int spawnTimer;
    private static final int SPAWN_INTERVAL = 150;
    private static final int BOSS_HEALTH = 40;

    private boolean pickupSpawned;
```

*Figure 36a. BossAlien extends Alien; BOSS_HEALTH is a static constant.*

`src/holdtheorbit/entities/BossAlien.java` (lines 99–106)

```java
    @Override
    protected Animation activeAnimation() { return animation; }

    @Override
    public boolean isBoss() { return true; }

    @Override
    public boolean dropsPickup() { return true; }
```

*Figure 36b. BossAlien overrides dropsPickup() and the other hooks.*

`src/holdtheorbit/components/Shield.java` (lines 8–28)

```java
public class Shield {

    private int hitsRemaining;
    private double pulse;

    public Shield(int hits) {
        this.hitsRemaining = hits;
        this.pulse = 0;
    }

    public boolean isActive() {
        return hitsRemaining > 0;
    }

    public boolean absorbHit() {
        if (hitsRemaining > 0) {
            hitsRemaining--;
            return true;
        }
        return false;
    }
```

*Figure 37. Shield, the optional part aggregated by Spaceship.*

The link also works in the other direction. In the real classes there are a few more private fields than in the diagram, for example the timers and lists an alien uses for shooting. We left them out on purpose, so that the diagram shows the design and stays readable. Every member that **is** in the diagram exists in the code with exactly the same signature.

### Sequence diagram

The sequence diagram shows the objects talking to each other during one collision check.

<p align="center"><img src="docs/report/diagrams/sequence.png" width="90%" alt="Figure 38. A piercing bolt hits an armored alien."></p>

<p align="center"><em>Figure 38. A piercing bolt hits an armored alien.</em></p>

- The lifelines are the four objects involved: the game screen, the `CollisionManager`, one `PiercingProjectile` and one `ArmoredAlien`. A box on a lifeline (activation) shows when that object is working.
- The **loop** fragment with the guard `[each bolt × alien]` shows that the collision manager tests every bolt against every alien.
- Solid arrows are method calls and dashed arrows are return values. `canHit()` and `onHitTarget()` are declared in `Projectile`, but the overridden versions in `PiercingProjectile` run. This is dynamic binding: the collision manager never checks which kind of bolt or alien it has. Each object reacts according to its own class.
- The self-messages show work an object does inside itself. The alien flashes and loses health, and the piercing bolt remembers the alien (so it never hits the same alien twice) and counts down how many more aliens it can pass through.

### State diagram

The state diagram shows how the player moves between the screens and, inside the game screen, between playing, paused, game over and name entry.

<p align="center"><img src="docs/report/diagrams/states.png" width="90%" alt="Figure 39. Screens and game states."></p>

<p align="center"><em>Figure 39. Screens and game states.</em></p>

- Each transition is labelled with the event that causes it and, where needed, a guard in square brackets. **Start [rules valid]** has a guard because `RuleEngine` throws `InvalidRuleException` for a duplicate rule. The game then stays in the rule builder and shows the error.
- The **Game screen** is a composite state, because Playing, Paused, Game over and Name entry all belong to the same `GameScreen` object. Inside it they are stored in the private fields `paused`, `gameOver` and `enteringName`.
- Moving between the main menu, the rule builder and the game screen means replacing the active `Screen` object in `ScreenManager`. This is the State design pattern, so each state in the diagram matches a class in the code.
- Name entry is reached only with the guard **[score in top 5]**, and pressing Enter saves the score to the file before returning to Game over.

---

## User Guide

### Running the game

Only a JDK version 17 or later is needed. From the project folder:

```bash
javac -d out $(find src -name "*.java")
java -cp out holdtheorbit.Main
```

The game must be started from the project folder because images, music and the high-score file are loaded from `resources/`.

### Controls

| Key | Action |
|---|---|
| ↑ / ↓  or  W / S | Move the ship up and down |
| (automatic) | The ship fires on its own |
| P or Esc | Pause and resume |
| Mouse | Choose menu buttons and build rules |
| Letters, Backspace, Enter | Type your name for the leaderboard |

### How to play

- Destroy the aliens before they reach Earth. Each alien that gets through costs Earth one point of health.
- Avoid enemy bolts and kamikaze aliens. After a hit the ship blinks and is safe for a moment.
- Every fifth wave brings a boss that releases mini-aliens and drops a power-up when it is destroyed: shield, freeze, spread shot or piercing laser.
- Before a match, open Configure Rules to add up to three rules, for example WHEN kill streak 5, DO shield 2.
- A good score earns a place in the top five, which is saved for the next session.

---

## Conclusion

Hold the Orbit shows how the main object-oriented principles fit together in one complete program. Information hiding and encapsulation keep every object in a valid state. Inheritance and abstraction remove duplicated code across the entity hierarchy, while composition lets the ship change weapons and shields during play. The four kinds of polymorphism, together with small interfaces and multityping, let the game loop, the collision code and the rule engine work with any current or future type. Our own checked exceptions make errors visible and handled, and the rule builder follows the Open/Closed principle, so it can grow by adding classes instead of editing existing ones.

Building the game this way made the later features (Earth health, the kamikaze alien, the piercing laser and the timed freeze rule) small additions instead of rewrites. As future work we would show file errors inside the game window instead of only on the error output, add sound effects through the same `SoundManager`, and extend the unit tests to the collision code.
