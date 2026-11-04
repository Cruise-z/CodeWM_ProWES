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
 * This class manages the game lifecycle and coordinates
 * interactions between game entities.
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
     * @param brick Reference to a game brick
     * @param collision Reference to collision handler
     * @param score Reference to score manager
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method controls the game execution flow,
     * handling ball movement, collision detection,
     * and score updates.
     * 
     * @return int Exit code
     */
    int run();
};

#endif // GAME_H