#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game lifecycle and coordinates between game entities
 * 
 * The GameEngine manages the main game loop and handles interactions between
 * Tank, Projectile, and Score objects. It serves as the central coordinator
 * for all game activities.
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
     * This method starts the game execution and manages the sequence of
     * operations including tank movement, projectile firing, and collision
     * detection.
     */
    void run();

private:
    Tank* tank_;          //!< Pointer to the game tank entity
    Projectile* projectile_; //!< Pointer to the projectile entity
    Score* score_;        //!< Pointer to the scoring system
};

#endif // GAMEENGINE_H