#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates interactions between game entities
 * 
 * The GameEngine manages the overall flow of the tank game, including:
 * - Initializing game components
 * - Running the main game loop
 * - Handling tank movements and firing
 * - Managing projectile physics and collisions
 * - Tracking and updating the score
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object
     * 
     * Initializes all game components including the tank, projectile, and score systems
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object
     * 
     * Cleans up any resources managed by the game engine
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * Executes the game loop which handles:
     * - Tank movement
     * - Tank firing
     * - Projectile movement
     * - Collision detection
     * - Score updates
     * 
     * The loop continues until the game is explicitly ended
     */
    void run();

private:
    // Game components
    Tank* tank_;          ///< Pointer to the main tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the scoring system
    
    // Game state
    bool game_running_;   ///< Flag indicating if the game is currently running
};

#endif // GAMEENGINE_H