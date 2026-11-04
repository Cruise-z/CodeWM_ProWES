#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages the interaction between game entities.
 * 
 * The GameEngine class is responsible for initializing game components,
 * running the main game loop, and coordinating the behavior of tanks,
 * projectiles, and the scoring system.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine object.
     * 
     * Initializes the game components including tank, projectile, and score.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * This method contains the primary game loop which handles:
     * - Tank movement
     * - Tank firing
     * - Projectile movement
     * - Collision detection
     * - Score updates
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the game projectile entity
    Score* score_;         ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H