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
     * This method contains the primary game loop that handles updating
     * game state, processing input, rendering (if applicable), and managing
     * interactions between game entities.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the game tank entity
    Projectile* projectile_;  ///< Pointer to the projectile entity
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H