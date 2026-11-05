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
     * This method contains the primary game loop logic
     * that orchestrates the movement of game entities
     * and handles collisions.
     * 
     * @return int Exit code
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