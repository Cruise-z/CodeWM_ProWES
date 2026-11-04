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
 * This class manages the game lifecycle and coordinates interactions
 * between game entities including Ball, Paddle, Brick, Collision,
 * and Score.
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
     * @param ball Reference to the ball entity
     * @param paddle Reference to the paddle entity
     * @param brick Reference to the brick entity
     * @param collision Reference to the collision detection system
     * @param score Reference to the score tracking system
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, 
         Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method controls the game flow, updating game state
     * and handling interactions between game entities.
     * 
     * @return int Exit code
     */
    int run();
};

#endif // GAME_H