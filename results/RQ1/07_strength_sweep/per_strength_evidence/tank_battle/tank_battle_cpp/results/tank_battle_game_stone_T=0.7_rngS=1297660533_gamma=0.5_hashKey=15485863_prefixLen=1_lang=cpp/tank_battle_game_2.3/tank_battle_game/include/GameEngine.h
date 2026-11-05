#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game loop and manages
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
     * This method initializes the game state and then enters the main
     * game loop where it updates game entities and handles user input.
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H