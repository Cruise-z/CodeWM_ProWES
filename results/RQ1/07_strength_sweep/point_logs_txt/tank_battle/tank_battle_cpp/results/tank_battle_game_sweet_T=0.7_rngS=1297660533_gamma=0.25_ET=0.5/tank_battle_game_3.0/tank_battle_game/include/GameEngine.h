#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages game entities.
 * 
 * The GameEngine class is responsible for controlling the overall game flow,
 * coordinating between different game entities, and managing the game state.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine object.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * This method initializes the game and enters the main loop where it
     * updates game state, handles user input, renders the game, and checks
     * for game over conditions.
     */
    void run();

private:
    Tank* tank_;          ///< Pointer to the game tank entity
    Projectile* projectile_; ///< Pointer to the game projectile entity
    Score* score_;        ///< Pointer to the scoring system
};

#endif // GAMEENGINE_H