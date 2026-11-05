#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages game entities.
 * 
 * The GameEngine class is responsible for coordinating the game lifecycle,
 * managing the tank, projectile, and score entities, and handling the main
 * game loop execution.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object.
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object.
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop.
     * 
     * This method initializes the game state and executes the main game loop
     * until the game ends.
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the current projectile entity
    Score* score_;         ///< Pointer to the scoring system
    
    /**
     * @brief Initialize game components.
     * 
     * Sets up the initial state of the game including creating entities
     * and initializing the score.
     */
    void initialize();

    /**
     * @brief Update game state.
     * 
     * Handles updating all game entities and checking for collisions.
     */
    void update();

    /**
     * @brief Render game state.
     * 
     * Updates the display or output representation of the game state.
     */
    void render();
};

#endif // GAMEENGINE_H