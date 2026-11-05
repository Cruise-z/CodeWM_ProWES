#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game loop and manages game entities.
 * 
 * The GameEngine class is responsible for coordinating the interaction between
 * tanks, projectiles, and the scoring system. It provides the main game loop
 * and manages the overall game state.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object.
     * 
     * Initializes the game engine with default game state.
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object.
     * 
     * Cleans up any resources held by the game engine.
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop.
     * 
     * Executes the game loop which handles tank movement, firing,
     * projectile movement, collision detection, and scoring updates.
     */
    void run();

private:
    Tank* tank_;          //!< Pointer to the game tank entity
    Projectile* projectile_; //!< Pointer to the current projectile
    Score* score_;        //!< Pointer to the scoring system
    
    // Private helper methods for game logic
    void update_tank();
    void update_projectile();
    void check_collisions();
};

#endif // GAMEENGINE_H