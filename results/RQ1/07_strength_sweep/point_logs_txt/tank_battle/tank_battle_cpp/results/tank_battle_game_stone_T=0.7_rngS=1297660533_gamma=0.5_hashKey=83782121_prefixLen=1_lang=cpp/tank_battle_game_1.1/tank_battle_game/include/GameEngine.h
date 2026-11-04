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
 * and coordinates all game activities.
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
     * This method initializes the game state and runs the main game loop
     * until the game ends. It handles tank movement, projectile firing,
     * collision detection, and score updates.
     */
    void run();

private:
    // Game entities
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;

    // Game state
    bool game_running_;
};

#endif // GAMEENGINE_H