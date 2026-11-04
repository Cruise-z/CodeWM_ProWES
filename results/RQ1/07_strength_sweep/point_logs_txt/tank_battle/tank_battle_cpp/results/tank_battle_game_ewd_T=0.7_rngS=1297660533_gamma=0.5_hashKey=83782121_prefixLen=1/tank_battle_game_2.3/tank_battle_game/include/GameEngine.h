#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game loop and coordinates
 *        all game entities and systems.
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
     * This method controls the flow of the game, including updating
     * game state, handling user input, and rendering (if applicable).
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H