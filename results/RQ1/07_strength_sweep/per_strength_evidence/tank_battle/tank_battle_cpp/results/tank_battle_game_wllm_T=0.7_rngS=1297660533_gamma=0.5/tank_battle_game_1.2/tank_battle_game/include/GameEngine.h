#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages interactions between game entities.
 * 
 * The GameEngine class is responsible for coordinating the main game loop,
 * handling tank movements, projectile firing, collision detection, and score updates.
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
     * This method initializes the game state and executes the game loop
     * until the game ends.
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H