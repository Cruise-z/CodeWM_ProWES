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
 * - Managing game state
 */
class Game {
private:
    Ball& ball;          ///< Reference to the game ball
    Paddle& paddle;      ///< Reference to the game paddle
    Brick& brick;        ///< Reference to a game brick
    Collision& collision;///< Reference to the collision detector
    Score& score;        ///< Reference to the score manager

public:
    /**
     * @brief Construct a new Game object
     * 
     * @param ball Reference to the ball object
     * @param paddle Reference to the paddle object
     * @param brick Reference to the brick object
     * @param collision Reference to the collision detector
     * @param score Reference to the score manager
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method contains the primary game loop logic,
     * updating game objects and handling game events.
     * 
     * @return int Exit status of the game
     */
    int run();
};

#endif // GAME_H