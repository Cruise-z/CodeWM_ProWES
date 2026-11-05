#ifndef GAMEENGINE_H
#define GAMEENGINE_H

#include <memory>

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game loop and manages game entities.
 * 
 * This class handles the main game flow, including initializing game objects,
 * updating their states, and managing the overall game logic.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine object.
     * 
     * Initializes the game engine with default settings and creates
     * the necessary game entities.
     */
    GameEngine();

    /**
     * @brief Destroys the GameEngine object.
     * 
     * Cleans up any resources managed by the game engine.
     */
    ~GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which includes updating game state,
     * handling user input, rendering, and managing game events.
     * 
     * @throws std::exception if an error occurs during game execution.
     */
    void run();

private:
    // Game entities managed by the engine
    std::unique_ptr<Tank> tank_;
    std::unique_ptr<Projectile> projectile_;
    std::unique_ptr<Score> score_;
};

#endif // GAMEENGINE_H