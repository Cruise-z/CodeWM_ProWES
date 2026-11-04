#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game loop and manages game objects.
 * 
 * The GameEngine class is responsible for managing the lifecycle of the game,
 * coordinating between different game entities like Tank, Projectile, and Score,
 * and handling the main game loop execution.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine object.
     * 
     * Initializes the game engine with default settings and creates the necessary
     * game objects (tank, projectile, score).
     */
    GameEngine();

    /**
     * @brief Destroys the GameEngine object.
     * 
     * Cleans up any resources held by the game engine.
     */
    ~GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which includes updating game state, handling
     * input, rendering, and managing interactions between game objects.
     */
    void run();

private:
    // Game objects managed by the engine
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H