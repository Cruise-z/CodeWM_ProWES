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
 * initializing game objects, running the game loop, and handling
 * interactions between game entities.
 */
class Game {
private:
    Ball& ball;           ///< Reference to the game ball
    Paddle& paddle;       ///< Reference to the game paddle
    Brick& brick;         ///< Reference to a game brick
    Collision& collision; ///< Reference to collision detection system
    Score& score;         ///< Reference to score tracking system

public:
    /**
     * @brief Construct a new Game object
     * 
     * @param ball Reference to the ball instance
     * @param paddle Reference to the paddle instance
     * @param brick Reference to the brick instance
     * @param collision Reference to the collision detection system
     * @param score Reference to the score tracking system
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, 
         Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method executes the primary game logic loop,
     * updating game state and handling user input.
     * 
     * @return int Exit code of the game
     */
    int run();
};

#endif // GAME_H