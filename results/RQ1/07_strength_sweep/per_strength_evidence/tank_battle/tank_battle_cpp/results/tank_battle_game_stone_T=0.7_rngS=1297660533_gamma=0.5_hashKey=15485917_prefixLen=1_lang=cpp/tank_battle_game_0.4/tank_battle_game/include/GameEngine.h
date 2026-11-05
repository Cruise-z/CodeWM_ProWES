#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game components
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * components, running the main game loop, and handling interactions between
 * game entities.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object
     * 
     * Initializes all game components including the tank, projectile, and score.
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object
     * 
     * Cleans up any resources held by the game components.
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * Executes the game loop which handles tank movement, firing,
     * projectile movement, collision detection, and score updates.
     */
    void run();

private:
    // Game components
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H