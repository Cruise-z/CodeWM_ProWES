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
 * This class manages the overall game lifecycle, including
 * initializing game objects, running the game loop, and handling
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
     * @param collision Reference to the collision handler
     * @param score Reference to the score manager
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method contains the primary game loop logic that
     * updates game state, handles collisions, and manages
     * the overall game progression.
     * 
     * @return int Exit code
     */
    int run();
};

#endif // GAME_H