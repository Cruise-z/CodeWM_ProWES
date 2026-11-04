#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game lifecycle
 * 
 * This class manages the interaction between game entities including
 * tanks, projectiles, and the scoring system. It controls the game loop
 * and coordinates all game activities.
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
     * This method starts the game execution and manages the game lifecycle,
     * including updating game state, handling collisions, and managing scores.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the scoring system
    
    /**
     * @brief Initialize game components
     * 
     * Sets up the initial state of all game entities including
     * creating tank, projectile, and score objects.
     */
    void initialize();
    
    /**
     * @brief Update game state
     * 
     * Handles the logic for moving entities, checking collisions,
     * and updating the score based on game events.
     */
    void update();
    
    /**
     * @brief Render game state
     * 
     * Updates the visual representation of the game state.
     * In a headless environment, this might be a no-op.
     */
    void render();
};

#endif // GAMEENGINE_H