#ifndef GAME_ENGINE_H
#define GAME_ENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and manages interactions between game entities
 */
class GameEngine {
public:
    /**
     * @brief Construct a new Game Engine object
     */
    GameEngine();

    /**
     * @brief Destroy the Game Engine object
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAME_ENGINE_H