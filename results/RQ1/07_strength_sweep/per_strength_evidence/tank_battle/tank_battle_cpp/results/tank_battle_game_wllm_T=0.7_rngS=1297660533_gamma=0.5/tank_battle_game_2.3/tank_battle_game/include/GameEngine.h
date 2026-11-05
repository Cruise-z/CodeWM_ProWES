#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages game entities.
 * 
 * The GameEngine class is responsible for coordinating the game's lifecycle,
 * managing the tank, projectile, and score objects, and controlling the main
 * game loop execution.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes the game engine with default game state.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * This method contains the primary game loop logic that orchestrates
     * the movement of tanks, firing of projectiles, and collision detection.
     * The loop continues until the game is explicitly stopped.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the game's tank entity
    Projectile* projectile_;  ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H