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
     * @brief Construct a new GameEngine object
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * This method initializes the game state and runs the primary game loop
     * until the game ends. It handles updating game entities and managing
     * game flow.
     */
    void run();

private:
    // Game entities managed by this engine
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H