#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages interactions between game entities
 * 
 * The GameEngine class serves as the central coordinator for the tank game,
 * managing the lifecycle of tanks, projectiles, and scoring.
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
     * This method orchestrates the game execution by calling the appropriate
     * methods on the managed entities in the correct sequence.
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the main tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;         ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H