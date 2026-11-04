#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game entities
 * 
 * The GameEngine manages the lifecycle of the game, including:
 * - Initializing game entities
 * - Running the main game loop
 * - Handling interactions between entities
 * - Updating the score system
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
     * This method initializes the game state and runs the primary game loop
     * which handles updating all game entities and checking for collisions.
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H