#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game lifecycle
 * 
 * The GameEngine manages the interaction between game entities including
 * Tank, Projectile, and Score components. It controls the main game loop
 * and coordinates the behavior of all game elements.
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
     * This method starts the game execution and manages the game lifecycle,
     * including tank movement, projectile handling, and score updates.
     */
    void run();

private:
    // Game components managed by the engine
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H