# Super Mario Bros 2D Platformer

A Java-based 2D platformer game inspired by Super Mario Bros, built with JavaFX.

## ✅ Current Features

- **Player Movement**: Move left/right with arrow keys or WASD, jump with spacebar or up arrow
- **Platform Physics**: Gravity, collision detection, and platforming mechanics
- **Basic Level**: Ground platform and floating platforms
- **Smooth Gameplay**: 60 FPS game loop with delta time-based updates
- **Test Suite**: Core game logic verified with automated tests

## Prerequisites

- Java 17 or higher
- Maven 3.6 or higher

## How to Run

1. **Clone or download the project**

2. **Navigate to the project directory:**
   ```bash
   cd SuperMarioBros
   ```

3. **Install dependencies:**
   ```bash
   mvn clean install
   ```

4. **Run the game:**
   ```bash
   mvn javafx:run
   ```

5. **Test the logic (optional):**
   ```bash
   mvn compile && java -cp target/classes com.supermariobros.GameTest
   ```

## Controls

- **Left/Right Arrow** or **A/D**: Move left/right
- **Spacebar** or **Up Arrow/W**: Jump

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/supermariobros/
│   │       ├── Main.java          # Application entry point
│   │       ├── Game.java          # Main game controller
│   │       ├── GameWorld.java     # Game world and level management
│   │       ├── Entity.java        # Base class for game entities
│   │       ├── Player.java        # Player character implementation
│   │       ├── Platform.java      # Platform objects
│   │       └── GameTest.java      # Test suite for game logic
│   └── resources/                 # Game assets (images, sounds, etc.)
pom.xml                            # Maven configuration
README.md                          # This file
```

## Development Roadmap

- [ ] Add enemy entities (Goombas, Koopas)
- [ ] Implement power-ups and collectibles
- [ ] Add sound effects and background music
- [ ] Create multiple levels
- [ ] Add scoring system
- [ ] Implement multiplayer support
- [ ] Add sprite animations
- [ ] Create level editor

## Technologies Used

- **Java 17**: Core programming language
- **JavaFX**: Graphics and UI framework
- **Maven**: Build and dependency management

## Testing

The project includes a comprehensive test suite that verifies:
- Entity creation and positioning
- Movement and physics calculations
- Collision detection algorithms
- Game world interactions

Run tests with:
```bash
mvn compile && java -cp target/classes com.supermariobros.GameTest
```

## Contributing

Feel free to fork this project and add your own features! This is a learning project, so contributions are welcome.

## License

This project is open source and available under the MIT License.