#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game entities
 * 
 * The GameEngine manages the lifecycle of the game, including:
 * - Initializing game components
 * - Running the main game loop
 * - Handling interactions between entities
 * - Updating the score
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
     * This method controls the flow of the game, calling appropriate
     * methods on game entities to update their state and handle collisions.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the game tank entity
    Projectile* projectile_;  ///< Pointer to the projectile entity
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H