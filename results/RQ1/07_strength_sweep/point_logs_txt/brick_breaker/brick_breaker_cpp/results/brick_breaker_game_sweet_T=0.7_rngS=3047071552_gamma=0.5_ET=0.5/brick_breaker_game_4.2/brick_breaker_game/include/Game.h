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
 * This class manages the overall game state and coordinates
 * the interaction between game entities including the ball,
 * paddle, bricks, collision detection, and scoring.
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
     * @param collision Reference to the collision detector
     * @param score Reference to the score manager
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method contains the primary game logic loop
     * that updates game state and handles interactions
     * between game entities.
     * 
     * @return int Exit code
     */
    int run();
};

#endif // GAME_H