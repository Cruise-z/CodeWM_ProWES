#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game loop and coordinates
 *        all game entities and systems.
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
     * This method controls the overall flow of the game, including:
     * - Updating tank positions
     * - Handling tank firing
     * - Moving projectiles
     * - Checking for collisions
     * - Updating the score
     */
    void run();

private:
    // Game entities and systems
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H