#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game components.
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game objects, running the main game loop, and handling interactions
 * between tanks, projectiles, and the scoring system.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes all game components including the tank, projectile,
     * and score tracking systems.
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
    Tank* tank_;          ///< Pointer to the main tank object
    Projectile* projectile_;  ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the score tracking system
};

#endif // GAME_ENGINE_H