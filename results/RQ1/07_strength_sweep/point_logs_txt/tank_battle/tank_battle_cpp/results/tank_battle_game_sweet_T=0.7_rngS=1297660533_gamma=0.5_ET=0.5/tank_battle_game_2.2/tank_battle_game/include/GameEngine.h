#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages interactions between game entities.
 * 
 * The GameEngine is responsible for initializing game components,
 * running the main game loop, and coordinating the behavior of tanks,
 * projectiles, and the scoring system.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes all game components including the tank, projectile,
     * and score systems.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which handles tank movement, firing,
     * projectile movement, collision detection, and score updates.
     * This method continues until the game is explicitly stopped.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H