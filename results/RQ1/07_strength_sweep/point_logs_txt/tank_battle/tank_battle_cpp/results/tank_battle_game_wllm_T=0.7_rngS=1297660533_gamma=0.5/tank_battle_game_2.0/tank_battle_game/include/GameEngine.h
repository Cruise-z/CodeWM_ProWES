#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game loop and manages game entities.
 * 
 * This class serves as the central coordinator for the tank game, handling
 * the game lifecycle and coordinating interactions between different game entities.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes the game engine with default settings and creates
     * the necessary game entities.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * This method contains the primary game loop logic that:
     * - Updates tank positions
     * - Handles tank firing
     * - Moves projectiles
     * - Checks for collisions
     * - Updates the score
     * 
     * The loop continues until the game is explicitly stopped.
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the current projectile entity
    Score* score_;         ///< Pointer to the scoring system
    
    static constexpr float kDefaultTankX_ = 0.0f;   ///< Default X coordinate for tank
    static constexpr float kDefaultTankY_ = 0.0f;   ///< Default Y coordinate for tank
    static constexpr float kDefaultProjectileSpeed_ = 1.0f; ///< Default projectile movement speed
};

#endif // GAMEENGINE_H