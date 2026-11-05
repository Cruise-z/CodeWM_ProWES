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
 * - Handling collisions between game objects
 * - Updating the score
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
     * This method contains the primary game loop that:
     * - Updates game objects
     * - Checks for collisions
     * - Updates the score
     * - Handles game state transitions
     * 
     * @return int Exit code of the game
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