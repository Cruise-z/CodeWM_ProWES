#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages interactions between game entities.
 * 
 * The GameEngine class is responsible for initializing game components,
 * running the main game loop, and coordinating the behavior of tanks,
 * projectiles, and the scoring system.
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
     * Executes the game loop which handles tank movement, firing,
     * projectile movement, collision detection, and score updates.
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the player's tank
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;         ///< Pointer to the scoring system
};

#endif // GAME_ENGINE_H