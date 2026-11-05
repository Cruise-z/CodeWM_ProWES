#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages interactions between game entities
 * 
 * The GameEngine is responsible for:
 * - Managing the main game loop
 * - Coordinating tank movement and firing
 * - Handling projectile movement and collision detection
 * - Updating the scoring system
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
     * This method executes the game loop which handles:
     * - Tank movement
     * - Tank firing
     * - Projectile movement
     * - Collision detection
     * - Score updates
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the main tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H