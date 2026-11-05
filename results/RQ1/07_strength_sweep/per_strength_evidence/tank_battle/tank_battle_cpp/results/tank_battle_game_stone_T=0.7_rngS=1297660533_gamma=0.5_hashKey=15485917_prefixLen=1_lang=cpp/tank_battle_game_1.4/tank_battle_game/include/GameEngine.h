#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages game entities.
 * 
 * The GameEngine class is responsible for coordinating the game lifecycle,
 * managing the tank, projectile, and score entities, and handling the main
 * game loop execution.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object.
     * 
     * Initializes the game engine with default settings and creates
     * the necessary game entities.
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object.
     * 
     * Cleans up any resources managed by the game engine.
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop.
     * 
     * Executes the primary game loop which handles tank movement,
     * projectile firing, projectile movement, collision detection,
     * and score updates.
     */
    void run();

private:
    Tank* tank_;         ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the current projectile entity
    Score* score_;       ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H