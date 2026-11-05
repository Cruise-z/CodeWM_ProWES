#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages game entities.
 * 
 * The GameEngine class is responsible for coordinating the game lifecycle,
 * managing the tank, projectile, and score entities, and handling the main
 * game loop execution.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object.
     * 
     * Initializes the game engine with default settings and creates
     * the necessary game entities.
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
     * Executes the game loop which handles tank movement, firing,
     * projectile movement, collision detection, and scoring updates.
     * This method will continue running until the game is explicitly stopped.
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