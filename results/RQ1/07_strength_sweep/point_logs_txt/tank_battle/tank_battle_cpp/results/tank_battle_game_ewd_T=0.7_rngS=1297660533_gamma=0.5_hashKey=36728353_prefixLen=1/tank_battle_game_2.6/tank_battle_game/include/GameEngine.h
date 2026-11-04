#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game lifecycle and coordinates between game entities
 * 
 * The GameEngine manages the main game loop and handles interactions
 * between tanks, projectiles, and the scoring system.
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
     * This method controls the overall game execution flow,
     * including tank movement, projectile handling, and scoring updates.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the scoring system
    
    /**
     * @brief Initialize game components
     * 
     * Sets up the initial state of all game entities.
     */
    void initialize();
    
    /**
     * @brief Update game state
     * 
     * Handles the logic for moving tanks, updating projectiles,
     * and checking for collisions.
     */
    void update();
    
    /**
     * @brief Render game state
     * 
     * Updates the visual representation of the game (placeholder for now).
     */
    void render();
};

#endif // GAMEENGINE_H