#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the main game loop and coordinates all game components
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game objects, running the main game loop, and handling the interaction
 * between different game entities.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine object
     * 
     * Initializes all game components including the tank, projectile,
     * and score tracking systems.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop
     * 
     * Executes the primary game loop which handles tank movement,
     * projectile firing and movement, and collision detection.
     * The loop continues until the game is explicitly stopped.
     */
    void run();

private:
    Tank& tank_;           ///< Reference to the game's tank entity
    Projectile& projectile_; ///< Reference to the game's projectile entity
    Score& score_;         ///< Reference to the game's scoring system
};

#endif // GAMEENGINE_H