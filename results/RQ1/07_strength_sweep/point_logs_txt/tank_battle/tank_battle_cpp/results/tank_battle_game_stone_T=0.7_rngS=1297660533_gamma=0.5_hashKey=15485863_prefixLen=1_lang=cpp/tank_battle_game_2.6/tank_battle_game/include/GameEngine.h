#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the main game loop and coordinates all game components
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game objects, running the main game loop, and handling game state transitions.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance
     * 
     * Initializes all game components including the tank, projectile, and score.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop
     * 
     * Executes the core game logic including tank movement, projectile firing,
     * projectile movement, and collision detection.
     */
    void run();

private:
    Tank* tank_;        ///< Pointer to the game tank object
    Projectile* projectile_;  ///< Pointer to the projectile object
    Score* score_;      ///< Pointer to the score tracking object
};

#endif // GAMEENGINE_H