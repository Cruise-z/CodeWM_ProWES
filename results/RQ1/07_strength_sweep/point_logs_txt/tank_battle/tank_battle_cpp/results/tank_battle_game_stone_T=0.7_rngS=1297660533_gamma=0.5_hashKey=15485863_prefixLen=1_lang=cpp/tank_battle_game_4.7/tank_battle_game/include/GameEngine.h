#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the main game loop and manages interactions between game components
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
     * This method orchestrates the game flow by calling the appropriate methods
     * on the tank, projectile, and score objects.
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H