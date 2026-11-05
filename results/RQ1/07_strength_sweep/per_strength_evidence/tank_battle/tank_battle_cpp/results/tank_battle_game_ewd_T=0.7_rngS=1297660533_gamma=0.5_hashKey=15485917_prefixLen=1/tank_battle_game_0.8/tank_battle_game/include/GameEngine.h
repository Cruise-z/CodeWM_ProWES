#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages interactions between game entities
 * 
 * The GameEngine class serves as the central coordinator for the tank game,
 * managing the lifecycle of the game and coordinating interactions between
 * tanks, projectiles, and the scoring system.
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
     * This method executes the primary game loop which handles:
     * - Tank movement
     * - Tank firing
     * - Projectile movement
     * - Collision detection
     * - Score updates
     */
    void run();

private:
    // Game entities managed by this engine
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H