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
     * This method initializes the game state and runs the primary game loop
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