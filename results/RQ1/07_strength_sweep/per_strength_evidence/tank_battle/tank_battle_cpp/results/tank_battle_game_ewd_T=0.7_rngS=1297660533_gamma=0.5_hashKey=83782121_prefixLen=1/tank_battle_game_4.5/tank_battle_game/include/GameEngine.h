#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game loop and coordinates
 *        interactions between game entities.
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
     * This method manages the game lifecycle, including updating game state,
     * handling user input, and rendering the game.
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H