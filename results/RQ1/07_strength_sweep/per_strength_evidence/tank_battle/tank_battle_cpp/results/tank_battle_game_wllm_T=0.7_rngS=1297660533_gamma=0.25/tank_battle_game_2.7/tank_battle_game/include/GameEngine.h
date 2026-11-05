#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates between game entities.
 * 
 * The GameEngine manages the overall game state, including tank movement,
 * projectile firing, collision detection, and scoring.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes the game components but does not start the game loop.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * This method contains the primary game logic loop where updates
     * and rendering would occur in a full implementation.
     * For this minimal version, it performs basic setup and cleanup.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the player's tank
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;        ///< Pointer to the score tracking system
};

#endif // GAMEENGINE_H