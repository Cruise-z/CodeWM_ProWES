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
     * @brief Constructs a new GameEngine object
     */
    GameEngine();

    /**
     * @brief Destroys the GameEngine object
     */
    ~GameEngine();

    /**
     * @brief Runs the main game loop
     * 
     * This method initializes the game state and then runs the main game loop,
     * which continues until the game is explicitly stopped or ended.
     */
    void run();

private:
    // Game components managed by this engine
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H