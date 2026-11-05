#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game lifecycle and coordinates between game entities
 * 
 * The GameEngine class manages the overall game flow, including:
 * - Initializing game components
 * - Running the main game loop
 * - Handling interactions between tanks, projectiles, and scoring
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
     * This method orchestrates the game execution, calling appropriate
     * methods on tank, projectile, and score components in the correct order.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the projectile entity
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H