#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the main game loop and coordinates all game components
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game objects, running the main game loop, and handling the interaction
 * between different game entities.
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
     * This method initializes the game state and runs the main game loop
     * until the game ends. It coordinates updates and interactions between
     * the tank, projectiles, and scoring system.
     */
    void run();

private:
    // Game components
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H