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
     * @brief Construct a new Game Engine object
     */
    GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * This method initializes the game state and runs the primary game loop
     * until the game ends. It handles tank movement, projectile firing,
     * collision detection, and score updates.
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the main tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;         ///< Pointer to the scoring system
    
    // Private helper methods for game logic
    void update_tank();
    void update_projectile();
    void check_collisions();
};

#endif // GAMEENGINE_H