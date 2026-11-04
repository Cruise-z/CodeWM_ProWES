#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game entities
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
     * This method orchestrates the game flow by:
     * 1. Initializing game state
     * 2. Processing input
     * 3. Updating game entities
     * 4. Rendering (if applicable)
     * 5. Checking win/lose conditions
     * 
     * @return int Exit code for the application
     */
    int run();

private:
    // Game entities managed by this engine
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H