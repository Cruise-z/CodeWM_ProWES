#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game lifecycle, managing the interaction
 *        between tank, projectile, and score components.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     *        This method orchestrates the game's execution flow.
     */
    void run();

private:
    Tank tank_;
    Projectile projectile_;
    Score score_;
};

#endif // GAMEENGINE_H