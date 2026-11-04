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
 * - Managing game state and scoring
 */
class Game {
public:
    /**
     * @brief Construct a new Game object
     * 
     * Initializes all game components including ball, paddle, bricks,
     * collision detector, and score tracker.
     */
    Game();

    /**
     * @brief Destroy the Game object
     * 
     * Cleans up any resources managed by the game.
     */
    ~Game();

    /**
     * @brief Run the main game loop
     * 
     * Executes the game loop which handles:
     * - Updating game state
     * - Detecting collisions
     * - Updating scores
     * - Rendering (in a full implementation)
     * 
     * @return int Exit code indicating success or failure
     */
    int run();

private:
    // Game components
    Ball* ball_;
    Paddle* paddle_;
    Brick* bricks_;  // Assuming multiple bricks, pointer to array
    Collision* collision_;
    Score* score_;

    // Game state
    bool is_running_;
    static const int kNumBricks = 10;  // Example constant
};

#endif // GAME_H