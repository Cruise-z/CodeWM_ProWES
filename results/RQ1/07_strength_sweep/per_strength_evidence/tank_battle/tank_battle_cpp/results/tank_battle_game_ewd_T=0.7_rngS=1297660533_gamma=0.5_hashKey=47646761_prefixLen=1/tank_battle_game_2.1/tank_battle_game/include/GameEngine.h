#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages the interaction between game entities.
 * 
 * The GameEngine is responsible for initializing game components, running the main game loop,
 * and coordinating the behavior of tanks, projectiles, and the scoring system.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes all game components including the tank, projectile, and score system.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which handles tank movement, firing, projectile updates,
     * collision detection, and score updates until the game ends.
     */
    void run();

private:
    Tank tank_;           ///< The player's tank entity
    Projectile projectile_;///< The current projectile entity
    Score score_;         ///< The scoring system
};

#endif // GAME_ENGINE_H