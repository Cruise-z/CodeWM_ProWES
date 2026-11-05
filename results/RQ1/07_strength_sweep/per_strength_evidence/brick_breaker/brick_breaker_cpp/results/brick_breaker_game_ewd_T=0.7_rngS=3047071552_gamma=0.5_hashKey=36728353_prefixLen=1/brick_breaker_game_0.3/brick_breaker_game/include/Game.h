#ifndef GAME_H
#define GAME_H

class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Main game orchestrator class
 * 
 * This class manages the overall game lifecycle, including:
 * - Initializing game components
 * - Running the main game loop
 * - Handling game state transitions
 * - Coordinating interactions between game entities
 */
class Game {
public:
    /**
     * @brief Construct a new Game object
     * 
     * Initializes all game components with default values
     */
    Game();

    /**
     * @brief Destroy the Game object
     * 
     * Cleans up any resources managed by the game
     */
    ~Game();

    /**
     * @brief Run the main game loop
     * 
     * Executes the primary game logic including:
     * - Updating game state
     * - Handling user input
     * - Detecting collisions
     * - Updating scores
     * - Rendering game elements
     * 
     * @return int Exit code indicating success or failure
     */
    int run();

private:
    // Game components
    Ball* ball_;
    Paddle* paddle_;
    Brick* brick_;
    Collision* collision_;
    Score* score_;
};

#endif // GAME_H