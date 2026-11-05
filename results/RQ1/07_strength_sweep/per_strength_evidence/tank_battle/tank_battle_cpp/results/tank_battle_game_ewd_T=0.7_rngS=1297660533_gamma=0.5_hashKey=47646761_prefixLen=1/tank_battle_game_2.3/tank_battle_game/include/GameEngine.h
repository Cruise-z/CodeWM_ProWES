#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game lifecycle and coordinates between game entities.
 * 
 * The GameEngine manages the main game loop and handles interactions between
 * tanks, projectiles, and the scoring system.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * This method orchestrates the game flow including tank movement,
     * projectile firing, projectile movement, and collision detection.
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H