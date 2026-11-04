#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages game entities.
 * 
 * The GameEngine class is responsible for coordinating the game's lifecycle,
 * including initializing game entities, running the main game loop, and 
 * handling interactions between different game components.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes all game components including the tank, projectile, and score.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * This method contains the primary game loop logic which handles:
     * - Updating tank state
     * - Handling tank firing
     * - Moving projectiles
     * - Checking for collisions
     * - Updating the score
     * 
     * The loop continues until the game is explicitly stopped.
     */
    void run();

private:
    Tank* tank_;          /**< Pointer to the game's tank entity */
    Projectile* projectile_; /**< Pointer to the current projectile */
    Score* score_;        /**< Pointer to the scoring system */
};

#endif // GAMEENGINE_H