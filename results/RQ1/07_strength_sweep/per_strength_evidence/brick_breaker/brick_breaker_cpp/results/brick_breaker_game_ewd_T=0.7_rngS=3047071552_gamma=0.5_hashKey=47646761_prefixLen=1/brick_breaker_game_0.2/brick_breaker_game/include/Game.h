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
 * The Game class manages the overall game state and coordinates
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
    Game(Ball& ball, Paddle& paddle, Brick& brick, 
         Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * Executes the game loop which handles updating game state,
     * detecting collisions, and managing score.
     * 
     * @return int Exit code indicating success or failure
     */
    int run();
};

#endif // GAME_H