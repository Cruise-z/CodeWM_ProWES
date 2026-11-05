#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game lifecycle and coordinates between game entities
 * 
 * The GameEngine manages the main game loop and handles interactions between
 * Tank, Projectile, and Score components.
 */
class GameEngine {
private:
    Tank* tank;
    Projectile* projectile;
    Score* score;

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
     * This method orchestrates the game flow by calling appropriate methods
     * on the tank, projectile, and score components.
     */
    void run();
};

#endif // GAMEENGINE_H