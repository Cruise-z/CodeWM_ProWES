#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game entities
 * 
 * The GameEngine class manages the overall flow of the tank game,
 * including initializing game objects, running the main game loop,
 * and handling interactions between different game components.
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
     * This method initializes the game state and executes the main game loop
     * which handles updating game objects, processing input, and rendering
     * the current game state.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the game projectile entity
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H