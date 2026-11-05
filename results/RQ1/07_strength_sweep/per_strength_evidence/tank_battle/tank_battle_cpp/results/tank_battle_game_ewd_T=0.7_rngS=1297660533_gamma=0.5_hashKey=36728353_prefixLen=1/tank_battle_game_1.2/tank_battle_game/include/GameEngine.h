#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game entities.
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game objects, running the main game loop, and handling interactions
 * between different game entities.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object.
     * 
     * Initializes all game components including the tank, projectile,
     * and scoring system.
     */
    GameEngine();

    /**
     * @brief Run the main game loop.
     * 
     * This method starts the game execution and manages the flow
     * of the game until termination.
     */
    void run();

private:
    Tank& tank_;          ///< Reference to the game tank
    Projectile& projectile_;  ///< Reference to the game projectile
    Score& score_;        ///< Reference to the scoring system
};

#endif // GAMEENGINE_H