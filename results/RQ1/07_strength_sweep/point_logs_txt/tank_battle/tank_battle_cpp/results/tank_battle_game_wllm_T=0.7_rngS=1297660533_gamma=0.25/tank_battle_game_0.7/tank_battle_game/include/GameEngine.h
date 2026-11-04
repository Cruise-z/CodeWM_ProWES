#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game entities.
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game objects, running the main game loop, and handling game state updates.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes all game components including the tank, projectile,
     * and scoring system.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the game loop which handles tank movement, projectile
     * firing and movement, collision detection, and score updates.
     */
    void run();

private:
    Tank tank_;          ///< The player's tank entity
    Projectile projectile_; ///< The current projectile entity
    Score score_;        ///< The scoring system
};

#endif // GAMEENGINE_H