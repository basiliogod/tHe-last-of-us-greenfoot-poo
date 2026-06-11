# The Last of Us - Greenfoot OOP Game

A 2D local co-op post-apocalyptic action game inspired by *The Last of Us*, developed as the primary project for the **Object-Oriented Programming** course at the **University of Madeira** (2024/2025).

The engine is built on top of the **Greenfoot** platform, leveraging pure Java to orchestrate collision dynamics, custom physics mechanisms, and multi-tier state machines.

## Gameplay & Mechanics

- **Local Multiplayer Co-op:** Features native local dual-keyboard input mapping allowing players to control **Joel** and **Ellie** simultaneously to navigate levels collaboratively.
- **Custom Physics Engine:** Features a custom-coded kinematic gravity simulator (`movimentoVertical`) and terrain grounding detectors (`isOnGround`) replacing stock platform loops.
- **Dynamic Entities Framework:** Implements distinct zombie variations (Zombies 1 to 4) cycling unique procedural velocity, pathfinding criteria, and dynamic vector adjustments when hitting scenario boundaries.
- **Combat & Projectiles:** Implements dynamic entity instantiations for linear projectile physics, sound mapping triggers, and custom interval thresholds (`SHOOTCOOLDOWN`) to control weapon fire rates.
- **State and Progression Trackers:** Integrated lifecycle controllers managing multi-tier UI scoreboards, dynamic HUD rendering for player vector health indices, and seamless global multi-level scene switching.

##  Object-Oriented Programming Architecture

The engine design highlights full mastery over core OOP patterns:
1. **Multi-level Inheritance:** Class hierarchies are extended deeply beyond the base Greenfoot `Actor` template (e.g., `Actor` $\rightarrow$ `PersonagemGame` $\rightarrow$ `JoelGame` / `EllieGame`), optimizing common method reuse across character classes.
2. **Encapsulation:** Enforces safe scope visibility by mapping critical instance properties (like state ticks, entity health arrays, or positional boundaries) into `private` fields exposed exclusively via strict getters and setters (e.g., `setVida`, `getVidas`).
3. **Polymorphic Method Overriding:** Leverages the `@Override` directive to modify common actions globally. For example, standard entity damage routines are overridden in specialized objects (e.g., the `Boss` class) to trigger structural map changes and win conditions once health points deplete.
4. **Dynamic Object Binding:** Utilizes run-time type introspection (`instanceof` operations) to dynamically cross-reference bullet collision targets, allowing distinct scoring rules and audio arrays based on the sub-type of enemy destroyed.

## Repository Structure

```text
├── Projeto/
│   ├── images/               # UI graphics assets
│   ├── sounds/               # Sound effects and game audio tracks
│   ├── *.java                # Source Java code files
│   └── project.greenfoot     # Main Greenfoot environment project file
├── Relatorio.pdf             # Comprehensive technical architecture report
└── README.md                 # English documentation page
```

## Authors
- Guilherme Camacho Basílio
- Gustavo Queiroz Costa