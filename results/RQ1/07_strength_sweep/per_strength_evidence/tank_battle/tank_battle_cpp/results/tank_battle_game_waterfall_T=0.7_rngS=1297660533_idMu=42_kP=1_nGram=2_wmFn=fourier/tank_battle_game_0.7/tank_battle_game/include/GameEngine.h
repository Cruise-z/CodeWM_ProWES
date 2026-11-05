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
     * @brief Destroy the Game Engine object
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * This method starts the game execution and manages the game lifecycle,
     * including tank movement, projectile handling, and score updates.
     */
    void run();

private:
    // Game entities
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;

    // Private helper methods for game logic
    void update_tank();
    void update_projectile();
    void check_collisions();
};

#endif // GAMEENGINE_H