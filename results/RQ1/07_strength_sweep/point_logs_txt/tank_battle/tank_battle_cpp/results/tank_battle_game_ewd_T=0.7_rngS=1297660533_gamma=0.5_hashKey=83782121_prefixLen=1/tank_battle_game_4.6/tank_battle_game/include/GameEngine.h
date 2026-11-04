#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Main game engine that orchestrates the game loop and manages game entities
 * 
 * The GameEngine class is responsible for:
 * - Managing the main game loop
 * - Coordinating interactions between game entities
 * - Handling game state and progression
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop
     * 
     * This method initializes the game state and runs the main game loop,
     * which handles updates, input processing, and rendering.
     */
    void run();

private:
    // Game entities managed by the engine
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H