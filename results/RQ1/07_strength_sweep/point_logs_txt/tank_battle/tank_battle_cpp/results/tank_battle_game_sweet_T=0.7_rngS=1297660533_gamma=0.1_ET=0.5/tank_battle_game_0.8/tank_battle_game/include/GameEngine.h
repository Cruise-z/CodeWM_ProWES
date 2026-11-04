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
 * - Coordinating tank movements and actions
 * - Handling projectile physics and collisions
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
     * This method contains the primary game execution logic including:
     * - Tank movement updates
     * - Projectile movement and collision detection
     * - Score updates based on game events
     */
    void run();

private:
    Tank tank_;           ///< The player's tank entity
    Projectile projectile_;///< The current projectile entity
    Score score_;         ///< The scoring system
};

#endif // GAMEENGINE_H