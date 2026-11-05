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
 * This class manages the overall game lifecycle, including
 * initializing game objects, running the main game loop,
 * and handling game state transitions.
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
     * This method contains the primary game execution logic,
     * including updating game objects, checking for collisions,
     * and managing the game state.
     * 
     * @return int Exit code indicating success or failure
     */
    int run();

private:
    // Game objects
    Ball* ball_;
    Paddle* paddle_;
    Brick* brick_;
    Collision* collision_;
    Score* score_;

    // Game state
    bool is_running_;
};

#endif // GAME_H