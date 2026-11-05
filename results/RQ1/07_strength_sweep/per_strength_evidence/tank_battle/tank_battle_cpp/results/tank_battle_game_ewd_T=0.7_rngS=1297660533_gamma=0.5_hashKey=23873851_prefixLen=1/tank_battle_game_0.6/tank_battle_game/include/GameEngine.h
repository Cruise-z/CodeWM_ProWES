#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game entities
 * 
 * The GameEngine class manages the overall flow of the tank game,
 * including initializing game objects, running the main game loop,
 * and handling interactions between different game components.
 */
class GameEngine {
private:
    Tank* tank;           ///< Pointer to the game tank entity
    Projectile* projectile; ///< Pointer to the projectile entity
    Score* score;         ///< Pointer to the scoring system

public:
    /**
     * @brief Construct a new GameEngine object
     * 
     * Initializes pointers to game entities. Note that these are
     * not owned by the GameEngine and should be managed elsewhere.
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object
     * 
     * Cleans up any allocated resources if necessary.
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * Executes the primary game logic including:
     * - Updating tank position
     * - Handling tank firing
     * - Moving projectiles
     * - Checking collisions
     * - Updating score
     */
    void run();
};

#endif // GAMEENGINE_H