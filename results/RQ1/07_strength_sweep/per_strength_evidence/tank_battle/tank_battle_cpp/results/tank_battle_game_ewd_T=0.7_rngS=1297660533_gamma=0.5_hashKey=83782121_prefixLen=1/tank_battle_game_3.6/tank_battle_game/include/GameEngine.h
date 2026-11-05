#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the main game loop and coordinates all game components.
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game objects, running the main game loop, and handling the interaction
 * between different game entities.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes all game components including the tank, projectile,
     * and score tracking systems.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * Executes the primary game loop which handles updates to game state,
     * input processing, and rendering. The loop continues until the game
     * is explicitly stopped or a game over condition is met.
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H