#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages the interaction
 * between game entities.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine object.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAME_ENGINE_H