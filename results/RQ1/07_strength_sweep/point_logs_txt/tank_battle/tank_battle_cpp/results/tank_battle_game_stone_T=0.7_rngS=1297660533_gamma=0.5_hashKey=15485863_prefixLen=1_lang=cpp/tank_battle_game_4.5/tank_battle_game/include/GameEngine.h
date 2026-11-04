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
 * - Coordinating interactions between tanks, projectiles, and scoring
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance
     * 
     * Initializes all game components including tank, projectile, and score
     */
    GameEngine();

    /**
     * @brief Runs the main game loop
     * 
     * Executes the primary game logic including:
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