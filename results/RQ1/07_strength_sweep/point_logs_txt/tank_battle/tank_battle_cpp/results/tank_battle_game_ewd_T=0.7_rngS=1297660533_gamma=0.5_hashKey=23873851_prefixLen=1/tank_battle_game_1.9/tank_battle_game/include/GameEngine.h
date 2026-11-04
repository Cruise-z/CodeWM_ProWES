#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the gameplay
 * 
 * This class manages the game loop and coordinates interactions
 * between game entities like tanks, projectiles, and the scoring system.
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
     * This method contains the primary game logic flow,
     * including updating game state and handling interactions.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the main tank entity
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
     * Handles the logic for updating positions, checking collisions,
     * and managing game events.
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