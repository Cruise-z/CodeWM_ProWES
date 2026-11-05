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
     * @brief Constructs a new GameEngine instance
     * 
     * Initializes all game components including the tank, projectile,
     * and score system.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop
     * 
     * Executes the primary game logic including tank movement,
     * projectile firing and movement, collision detection, and
     * score updates.
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H