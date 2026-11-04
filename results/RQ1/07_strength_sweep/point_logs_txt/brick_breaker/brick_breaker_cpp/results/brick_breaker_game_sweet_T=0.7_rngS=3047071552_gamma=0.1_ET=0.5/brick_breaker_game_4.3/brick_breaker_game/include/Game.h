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
 * This class manages the overall game state and coordinates
 * the interaction between game entities including Ball, Paddle,
 * Brick, Collision, and Score.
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
     * @param score Reference to the score manager
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method executes the primary game logic including
     * updating game objects and handling collisions.
     * 
     * @return int Exit code of the game
     */
    int run();
};

#endif // GAME_H