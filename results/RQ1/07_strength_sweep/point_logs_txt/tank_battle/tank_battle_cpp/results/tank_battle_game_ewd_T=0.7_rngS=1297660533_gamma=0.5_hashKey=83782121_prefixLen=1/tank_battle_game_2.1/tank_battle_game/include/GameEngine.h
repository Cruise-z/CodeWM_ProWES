#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the main game loop and coordinates all game entities
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game objects, running the main game loop, and handling interactions between
 * different game components.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance
     */
    GameEngine();

    /**
     * @brief Runs the main game loop
     * 
     * This method controls the overall flow of the game, including:
     * - Updating tank positions
     * - Handling tank firing
     * - Moving projectiles
     * - Checking for collisions
     * - Updating the score
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the main tank entity
    Projectile* projectile_; ///< Pointer to the projectile entity
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H