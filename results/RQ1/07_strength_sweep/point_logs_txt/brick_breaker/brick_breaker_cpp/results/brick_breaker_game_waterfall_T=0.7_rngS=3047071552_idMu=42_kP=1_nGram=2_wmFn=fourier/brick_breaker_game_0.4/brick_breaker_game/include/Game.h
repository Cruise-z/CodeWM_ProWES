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
 * - Handling interactions between game entities
 * - Updating game state
 */
class Game {
public:
    /**
     * @brief Construct a new Game object
     */
    Game();

    /**
     * @brief Destroy the Game object
     */
    ~Game();

    /**
     * @brief Run the main game loop
     * 
     * This method contains the primary game loop logic that:
     * - Updates all game entities
     * - Checks for collisions
     * - Updates the score
     * - Handles game state transitions
     * 
     * @return int Exit code indicating success or failure
     */
    int run();

private:
    // Game entities
    Ball* ball_;
    Paddle* paddle_;
    Brick* brick_;
    
    // Game rules
    Collision* collision_;
    Score* score_;
};

#endif // GAME_H