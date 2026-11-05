#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages interactions between game entities
 * 
 * The GameEngine class is responsible for:
 * - Managing the main game loop
 * - Coordinating tank movements and firing
 * - Handling projectile movements and collision detection
 * - Updating the scoring system
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine object
     */
    GameEngine();

    /**
     * @brief Runs the main game loop
     * 
     * This method initializes the game state and runs the main game loop
     * until the game ends. It coordinates between all game entities.
     */
    void run();

private:
    Tank* tank_;           //!< Pointer to the game tank entity
    Projectile* projectile_; //!< Pointer to the projectile entity
    Score* score_;         //!< Pointer to the scoring system
};

#endif // GAMEENGINE_H