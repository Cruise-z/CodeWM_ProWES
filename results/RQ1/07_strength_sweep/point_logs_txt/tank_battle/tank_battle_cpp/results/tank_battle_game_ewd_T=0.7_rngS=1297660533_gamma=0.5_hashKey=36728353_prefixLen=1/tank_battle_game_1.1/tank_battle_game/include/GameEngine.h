#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game lifecycle and coordinates between game entities
 * 
 * The GameEngine manages the main game loop and handles interactions between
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
     * This method orchestrates the game flow by managing tank movements,
     * projectile updates, collision detection, and score tracking.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the projectile entity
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
     * Handles the core game logic including tank movement, projectile physics,
     * and collision detection.
     */
    void update();

    /**
     * @brief Render game state
     * 
     * Updates the visual representation of the game (placeholder for future implementation).
     */
    void render();
};

#endif // GAMEENGINE_H