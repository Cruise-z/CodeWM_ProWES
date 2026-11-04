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
     * This method contains the primary game loop logic which handles
     * updating game state, processing input, and rendering (if applicable).
     * The loop continues until the game is explicitly stopped.
     */
    void run();

private:
    Tank& tank_;           /**< Reference to the game tank entity */
    Projectile& projectile_; /**< Reference to the projectile entity */
    Score& score_;         /**< Reference to the scoring system */
};

#endif // GAMEENGINE_H