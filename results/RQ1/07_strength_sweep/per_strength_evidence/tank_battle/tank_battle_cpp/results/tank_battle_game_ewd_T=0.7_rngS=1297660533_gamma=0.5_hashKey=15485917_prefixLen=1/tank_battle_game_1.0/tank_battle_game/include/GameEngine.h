#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game lifecycle
 * 
 * This class manages the interaction between game entities including
 * tanks, projectiles, and the scoring system. It controls the main game loop
 * and coordinates the behavior of all game components.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object
     */
    GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * This method initializes the game state and runs the primary game loop
     * which handles updates, rendering, and game logic processing.
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the game projectile entity
    Score* score_;         ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H