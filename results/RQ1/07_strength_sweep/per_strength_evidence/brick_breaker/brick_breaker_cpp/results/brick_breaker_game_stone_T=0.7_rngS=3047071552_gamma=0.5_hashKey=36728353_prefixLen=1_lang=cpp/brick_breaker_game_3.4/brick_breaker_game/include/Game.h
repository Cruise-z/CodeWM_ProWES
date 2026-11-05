#ifndef GAME_H
#define GAME_H

class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Main game orchestration class
 * 
 * This class manages the overall game lifecycle, including
 * initializing game components, running the game loop,
 * and handling interactions between game entities.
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
     * This method controls the game execution flow,
     * updating all game entities and checking for collisions.
     * 
     * @return int Exit code
     */
    int run();

private:
    // Game components
    Ball* ball_;
    Paddle* paddle_;
    Brick* brick_;
    Collision* collision_;
    Score* score_;

    // Game state
    bool is_running_;
};

#endif // GAME_H