#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the main game loop and coordinates all game components
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game objects, running the main game loop, and handling the interaction
 * between different game entities.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance
     */
    GameEngine();

    /**
     * @brief Destroys the GameEngine instance
     */
    ~GameEngine();

    /**
     * @brief Runs the main game loop
     * 
     * This method initializes the game state and then enters the main
     * game loop where it updates all game components and handles user input.
     */
    void run();

private:
    // Game components managed by the engine
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H