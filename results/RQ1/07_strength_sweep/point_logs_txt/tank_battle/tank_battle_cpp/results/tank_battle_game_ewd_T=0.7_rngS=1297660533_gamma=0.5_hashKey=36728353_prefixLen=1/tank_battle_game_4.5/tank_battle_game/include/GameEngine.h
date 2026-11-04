#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game lifecycle and coordinates between game entities
 * 
 * The GameEngine manages the main game loop and delegates responsibilities
 * to Tank, Projectile, and Score objects.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * This method controls the overall game execution flow,
     * including tank movement, projectile firing, and collision detection.
     */
    void run();

private:
    Tank* tank_;        ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;      ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H