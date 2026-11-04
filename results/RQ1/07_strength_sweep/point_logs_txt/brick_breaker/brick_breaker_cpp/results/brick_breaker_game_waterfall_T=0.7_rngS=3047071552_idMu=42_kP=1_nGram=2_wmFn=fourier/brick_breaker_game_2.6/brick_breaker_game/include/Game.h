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
private:
    Ball& ball;          ///< Reference to the game ball
    Paddle& paddle;      ///< Reference to the game paddle
    Brick& brick;        ///< Reference to a game brick
    Collision& collision;///< Reference to collision detection system
    Score& score;        ///< Reference to score tracking system

public:
    /**
     * @brief Construct a new Game object
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @param brick Reference to the brick object
     * @param collision Reference to the collision detection object
     * @param score Reference to the score object
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method contains the primary game execution logic,
     * including updating game objects and checking for collisions.
     * 
     * @return int Exit status of the game
     */
    int run();
};

#endif // GAME_H