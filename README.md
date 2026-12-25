# Roll Dice Quest

[![CI](https://github.com/halilozel1903/RollDiceGame/actions/workflows/ci.yml/badge.svg)](https://github.com/halilozel1903/RollDiceGame/actions/workflows/ci.yml)
![Kotlin 2.5](https://img.shields.io/badge/Kotlin-2.5-7F52FF?logo=kotlin&logoColor=white)
![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)
![Android 8.0+](https://img.shields.io/badge/Android-8.0%2B-3DDC84?logo=android&logoColor=white)

<img src="docs/dice.jpg" width="200" align="right" alt="Two red dice">

An Android game in Kotlin and Jetpack Compose that turns rolling two dice into a small quest: six tables with rising targets, coins, powers and badges.

Every roll adds the total of the dice to your score. Reach the target of the table before the rolls run out, and you get coins and move on to the next one. If you miss it, the table starts again and you still earn some XP.

<br clear="right">

| Play | Powers | Badges | History | Dark theme |
| :---: | :---: | :---: | :---: | :---: |
| <img src="docs/screenshots/play.png" width="220" alt="Play"> | <img src="docs/screenshots/powers.png" width="220" alt="Powers"> | <img src="docs/screenshots/badges.png" width="220" alt="Badges"> | <img src="docs/screenshots/history.png" width="220" alt="History"> | <img src="docs/screenshots/dark.png" width="220" alt="Dark theme"> |

## Rules

| Roll | Bonus |
| --- | --- |
| A double | +8, or +12 with the Doubles Boost |
| Two or more doubles in a row | another 3 points for each double of the streak |
| A total of 7 | +5, or +13 with the Lucky Seven |

Once on every table you can take an extra roll.

| Table | Target | Rolls | XP | Coins |
| --- | ---: | ---: | ---: | ---: |
| Opening Table | 34 | 6 | 40 | 30 |
| Doubles Hunt | 46 | 6 | 55 | 40 |
| Risk Corridor | 58 | 7 | 70 | 55 |
| Critical Streak | 72 | 7 | 90 | 70 |
| Champion Table | 90 | 8 | 120 | 95 |
| Legend Tour | 112 | 8 | 155 | 125 |

Coins buy powers, which last until you start over:

| Power | Effect | Coins |
| --- | --- | ---: |
| Extra Attempt | One more roll on every table | 90 |
| Lucky Seven | +8 when the dice total 7 | 110 |
| Doubles Boost | +4 for a double | 130 |
| Master Training | 20% more XP for clearing a table | 170 |

There are also eight badges to collect, from the first roll to the last table. The game is saved after every move.

## How it works

```mermaid
flowchart LR
    UI[Compose screens] -->|intent| VM[DiceGameViewModel]
    VM -->|state, mutation| R[DiceGameReducer]
    R -->|new state| VM
    VM -->|state| UI
    VM --> Store[GameStore]
```

- [`DiceGameReducer`](app/src/main/java/com/halil/ozel/rolldicegame/game/DiceGameReducer.kt) holds all the rules. It is a plain function from one state to the next and knows nothing about Android, so the tests can play any roll they need.
- [`DiceGameCatalog`](app/src/main/java/com/halil/ozel/rolldicegame/game/DiceGameCatalog.kt) lists the tables, powers and badges. Change the numbers here to change the game.
- [`DiceGameViewModel`](app/src/main/java/com/halil/ozel/rolldicegame/ui/DiceGameViewModel.kt) rolls the dice, asks the reducer and saves the result.
- [`DieFace`](app/src/main/java/com/halil/ozel/rolldicegame/ui/DieFace.kt) draws a die on a `Canvas`, without image files.

## Run it

Open the project in a current Android Studio and run the `app` configuration, or build it from the command line with JDK 21:

```bash
git clone https://github.com/halilozel1903/RollDiceGame.git
cd RollDiceGame
./gradlew installDebug
```

Run the tests with `./gradlew testDebugUnitTest`.

## License

MIT, see [LICENSE](LICENSE).
