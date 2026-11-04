#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates interactions between game entities
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine object
     */
    GameEngine();

    /**
     * @brief Runs the main game loop
     * 
     * This method controls the flow of the game, including:
     * - Updating tank movements
     * - Handling tank firing
     * - Moving projectiles
     * - Checking for collisions
     * - Updating the score
     */
    void run();

private:
    Tank tank_;
    Projectile projectile_;
    Score score_;
};

#endif // GAMEENGINE_H