#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages game entities.
 * 
 * The GameEngine class is responsible for initializing game components,
 * running the main game loop, and coordinating interactions between
 * tanks, projectiles, and the scoring system.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object.
     * 
     * Initializes all game components including the tank, projectile,
     * and score tracking system.
     */
    GameEngine();

    /**
     * @brief Run the main game loop.
     * 
     * Executes the game loop which handles tank movement, firing,
     * projectile movement, collision detection, and score updates.
     * This method runs until the game is explicitly stopped.
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAME_ENGINE_H