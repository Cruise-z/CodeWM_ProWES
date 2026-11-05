#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game loop and manages game objects.
 * 
 * The GameEngine class is responsible for coordinating the interactions between
 * the tank, projectile, and score components during the game execution.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object.
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object.
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop.
     * 
     * This method initializes the game state and executes the main game loop,
     * handling updates to tank positions, projectile movements, and collision detection.
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;         ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H