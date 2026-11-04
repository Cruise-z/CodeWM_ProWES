#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game entities.
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game objects, running the main game loop, and handling interactions
 * between different game entities.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object.
     * 
     * Initializes all game components including the tank, projectiles,
     * and scoring system.
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object.
     * 
     * Cleans up any resources managed by the game engine.
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop.
     * 
     * Executes the game loop which handles tank movement, projectile
     * updates, collision detection, and scoring.
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the game's tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;         ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H