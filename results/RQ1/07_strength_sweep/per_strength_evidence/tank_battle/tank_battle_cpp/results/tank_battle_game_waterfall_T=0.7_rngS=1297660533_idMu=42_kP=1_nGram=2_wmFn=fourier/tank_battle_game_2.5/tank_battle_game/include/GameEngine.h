#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief GameEngine orchestrates the main game loop and manages game entities
 * 
 * This class serves as the central coordinator for the tank game, handling
 * the lifecycle of the game and managing interactions between different game
 * components like tanks, projectiles, and the scoring system.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object
     */
    GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * This method starts the game execution and manages the flow until
     * the game ends. It coordinates between tank movements, projectile
     * actions, and score updates.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the main tank entity
    Projectile* projectile_;  ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H