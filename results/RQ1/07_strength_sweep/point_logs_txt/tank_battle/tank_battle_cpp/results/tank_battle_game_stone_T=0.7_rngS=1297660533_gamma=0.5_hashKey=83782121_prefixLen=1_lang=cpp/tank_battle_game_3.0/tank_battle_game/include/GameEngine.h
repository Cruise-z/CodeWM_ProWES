#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game components.
 * 
 * The GameEngine manages the overall flow of the game, including:
 * - Initializing game objects
 * - Running the main game loop
 * - Handling interactions between tanks, projectiles, and scoring
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes all game components including the tank, projectile, and score.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which handles tank movement, projectile firing,
     * projectile movement, and collision detection.
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the main tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;         ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H