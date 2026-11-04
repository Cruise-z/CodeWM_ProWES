#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief GameEngine orchestrates the main game loop and coordinates
 *        interactions between game entities.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object
     */
    GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * This method controls the flow of the game, including:
     * - Updating tank positions
     * - Handling tank firing
     * - Moving projectiles
     * - Checking for collisions
     * - Updating the score
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H