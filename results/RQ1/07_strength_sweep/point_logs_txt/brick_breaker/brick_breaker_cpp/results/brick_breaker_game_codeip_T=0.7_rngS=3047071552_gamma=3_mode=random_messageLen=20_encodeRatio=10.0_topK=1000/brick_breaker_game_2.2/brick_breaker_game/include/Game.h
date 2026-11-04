#ifndef GAME_H
#define GAME_H

class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Game class orchestrates the main game loop and manages game entities.
 * 
 * This class serves as the central coordinator for all game components,
 * handling the game lifecycle, updating game state, and managing interactions
 * between the ball, paddle, bricks, collision detection, and scoring system.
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
     * This method initializes the game state and executes the main game loop
     * until the game ends. It handles input processing, game state updates,
     * rendering (if applicable), and cleanup.
     * 
     * @return int Exit code of the game
     */
    int run();

private:
    // Game entities and systems
    Ball* ball_;
    Paddle* paddle_;
    Brick* brick_;
    Collision* collision_;
    Score* score_;
};

#endif // GAME_H