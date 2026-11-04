#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages interactions between game entities
 * 
 * The GameEngine class serves as the central coordinator for the tank game,
 * handling the main game loop and managing the interactions between tanks,
 * projectiles, and the scoring system.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object
     */
    GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * Executes the game loop which handles tank movements, projectile updates,
     * collision detection, and score updates until the game ends.
     */
    void run();

private:
    Tank* tank_;           ///< Pointer to the main tank entity
    Projectile* projectile_; ///< Pointer to the current projectile
    Score* score_;         ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H