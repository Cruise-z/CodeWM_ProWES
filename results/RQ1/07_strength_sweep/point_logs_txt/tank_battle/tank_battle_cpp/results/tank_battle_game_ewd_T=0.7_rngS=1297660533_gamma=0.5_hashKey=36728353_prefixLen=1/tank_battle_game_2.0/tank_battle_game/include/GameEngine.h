#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game entities.
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game entities, running the main game loop, and handling game state updates.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes all game components including the tank, projectile,
     * and scoring system.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * This method controls the flow of the game, calling appropriate
     * methods on game entities to update their states and handle interactions.
     */
    void run();

private:
    Tank& tank_;          ///< Reference to the game tank entity
    Projectile& projectile_; ///< Reference to the game projectile entity
    Score& score_;        ///< Reference to the scoring system
    
    /**
     * @brief Updates the game state.
     * 
     * This internal method handles the logic for updating all game entities
     * and checking for collisions or other game events.
     */
    void update();
};

#endif // GAMEENGINE_H