# spaceships
_"I have no idea what I'm doing, but I'm doing it anyway..."_

Strategic real-time space-sim where you never see space at all.

## Building and running
Requires JDK 25. Maven is downloaded automatically by the included wrapper
(on Windows, use `mvnw.cmd` instead of `./mvnw`).

```sh
./mvnw package              # compile, run the tests and build the jar
./mvnw compile exec:java    # start the game
```

## Controls
The game currently uses jMonkeyEngine's default fly camera:

- `W` `A` `S` `D` to move, `Q` / `Z` to move up / down
- mouse to look around
- `Esc` to quit

## Project layout
- `src/main/java` - game code
- `src/main/resources` - exported models loaded by the game
- `assets-src` - Blender source files for those models (not included in the jar)
