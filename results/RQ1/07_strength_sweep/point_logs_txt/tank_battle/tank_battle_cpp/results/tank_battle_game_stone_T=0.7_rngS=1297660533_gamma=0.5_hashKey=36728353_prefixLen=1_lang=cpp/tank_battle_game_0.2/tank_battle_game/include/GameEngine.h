#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game lifecycle and coordinates between game entities
 * 
 * The GameEngine manages the main game loop and handles interactions between
 * tanks, projectiles, and the scoring system.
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
     * This method orchestrates the game flow by managing tank movements,
     * projectile firing and movement, and collision detection with scoring.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H