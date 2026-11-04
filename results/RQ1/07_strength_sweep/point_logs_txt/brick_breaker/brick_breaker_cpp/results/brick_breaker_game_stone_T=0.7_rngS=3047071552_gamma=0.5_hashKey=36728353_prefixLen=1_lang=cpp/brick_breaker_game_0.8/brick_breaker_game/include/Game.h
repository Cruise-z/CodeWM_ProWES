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
 * This class manages the overall game lifecycle and coordinates
 * interactions between game entities including Ball, Paddle, Brick,
 * Collision detection, and Score tracking.
 */
class Game {
private:
    Ball& ball;
    Paddle& paddle;
    Brick& brick;
    Collision& collision;
    Score& score;

public:
    /**
     * @brief Construct a new Game object
     * 
     * @param ball Reference to the game ball
     * @param paddle Reference to the game paddle
     * @param brick Reference to the game brick
     * @param collision Reference to the collision detector
     * @param score Reference to the score tracker
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * Executes the game loop which handles ball movement,
     * paddle control, collision detection, and score updates.
     * 
     * @return int Exit code indicating success or failure
     */
    int run();
};

#endif // GAME_H