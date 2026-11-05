#ifndef GAMEENGINE_H
#define GAMEENGINE_H

class Tank;
class Projectile;
class Score;

/**
 * @brief Orchestrates the game loop and coordinates all game entities.
 * 
 * The GameEngine manages the lifecycle of the game, including initializing
 * game objects, running the main game loop, and handling interactions
 * between different game entities.
 */
class GameEngine {
public:
    /**
     * @brief Construct a new GameEngine object.
     * 
     * Initializes all game components including the tank, projectiles,
     * and scoring system.
     */
    GameEngine();

    /**
     * @brief Destroy the GameEngine object.
     * 
     * Cleans up any resources managed by the game engine.
     */
    ~GameEngine();

    /**
     * @brief Run the main game loop.
     * 
     * Executes the primary game logic including tank movement,
     * projectile firing, and collision detection.
     * This method will continue running until the game is explicitly stopped.
     */
    void run();

private:
    // Game entities
    Tank* tank_;
    Projectile* projectile_;
    Score* score_;

    // Private helper methods for game logic
    void update_game_state();
    void handle_user_input();
    void process_collisions();
};

#endif // GAMEENGINE_H