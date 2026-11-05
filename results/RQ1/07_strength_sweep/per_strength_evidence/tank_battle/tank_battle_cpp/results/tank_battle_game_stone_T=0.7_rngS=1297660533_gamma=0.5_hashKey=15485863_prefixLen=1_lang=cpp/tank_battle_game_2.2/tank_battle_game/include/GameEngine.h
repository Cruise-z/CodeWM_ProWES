#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game loop and manages game objects.
 * 
 * The GameEngine class is responsible for managing the lifecycle of the game,
 * including initializing game objects, running the main game loop, and handling
 * interactions between different game entities.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine object.
     * 
     * Initializes all game components including the tank, projectile, and score.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * This method contains the primary game loop logic that coordinates
     * tank movement, firing, projectile updates, and collision detection.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the main tank object
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H