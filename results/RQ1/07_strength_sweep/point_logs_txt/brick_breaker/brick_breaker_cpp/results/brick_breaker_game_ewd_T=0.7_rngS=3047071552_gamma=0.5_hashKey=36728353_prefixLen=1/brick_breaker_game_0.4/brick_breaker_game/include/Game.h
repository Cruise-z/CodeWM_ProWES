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
 * This class manages the overall game lifecycle, coordinates
 * interactions between game entities, and controls the main game loop.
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
     * @param ball Reference to the game ball
     * @param paddle Reference to the game paddle
     * @param brick Reference to a game brick
     * @param collision Reference to collision detection system
     * @param score Reference to score tracking system
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method executes the primary game logic including:
     * - Updating ball position
     * - Updating paddle position
     * - Detecting collisions
     * - Handling brick destruction
     * - Updating score
     * 
     * @return int Exit code indicating success or failure
     */
    int run();
};

#endif // GAME_H