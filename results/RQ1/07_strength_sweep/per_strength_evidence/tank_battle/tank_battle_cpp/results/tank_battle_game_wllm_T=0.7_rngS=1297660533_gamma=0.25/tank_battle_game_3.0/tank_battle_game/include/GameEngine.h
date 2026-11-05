#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game entities.
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game entities, running the main game loop, and handling game state updates.
 */
class GameEngine {
public:
    /**
     * @brief Constructs a new GameEngine instance.
     * 
     * Initializes all game components including the tank, projectile,
     * and score systems.
     */
    GameEngine();

    /**
     * @brief Runs the main game loop.
     * 
     * This method contains the primary game loop logic that updates
     * game state, handles user input, and renders the game.
     * 
     * @throws std::exception if an error occurs during game execution.
     */
    void run();

private:
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;
};

#endif // GAMEENGINE_H