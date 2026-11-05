#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the main game loop and coordinates game entities
 * 
 * The GameEngine manages the lifecycle of the game, including:
 * - Initializing game components
 * - Running the main game loop
 * - Handling interactions between entities
 * - Updating the score system
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine object
     * 
     * Initializes all game components including tank, projectile, and score
     */
    GameEngine();

    /**
     * @brief Runs the main game loop
     * 
     * Executes the primary game logic including:
     * - Tank movement
     * - Tank firing
     * - Projectile movement
     * - Collision detection
     * - Score updates
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H