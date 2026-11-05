#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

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
     * This method executes the game loop which:
     * 1. Updates tank positions
     * 2. Handles tank firing
     * 3. Moves projectiles
     * 4. Checks for collisions
     * 5. Updates scores
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the player tank
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAME_ENGINE_H