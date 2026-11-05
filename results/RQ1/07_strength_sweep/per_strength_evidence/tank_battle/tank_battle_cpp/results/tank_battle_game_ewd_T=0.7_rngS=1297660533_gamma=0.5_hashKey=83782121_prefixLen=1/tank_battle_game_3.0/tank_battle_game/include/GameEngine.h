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
     * Executes the primary game logic cycle, which includes:
     * - Updating tank movement
     * - Handling tank firing
     * - Managing projectile movement
     * - Checking for collisions
     * - Updating the score
     * 
     * The loop continues until the game is explicitly stopped.
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the main tank entity
    Projectile* projectile_; ///< Pointer to the projectile entity
    Score* score_;         ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H