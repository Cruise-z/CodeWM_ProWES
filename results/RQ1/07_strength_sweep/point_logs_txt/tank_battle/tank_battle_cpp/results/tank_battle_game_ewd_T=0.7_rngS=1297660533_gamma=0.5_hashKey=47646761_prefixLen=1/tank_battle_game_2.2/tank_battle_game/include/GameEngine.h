#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages interactions between game entities.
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
     * This method orchestrates the game lifecycle, including tank movement,
     * projectile firing, projectile movement, and collision detection.
     */
    void run();

private:
    Tank tank_;
    Projectile projectile_;
    Score score_;
};

#endif // GAME_ENGINE_H