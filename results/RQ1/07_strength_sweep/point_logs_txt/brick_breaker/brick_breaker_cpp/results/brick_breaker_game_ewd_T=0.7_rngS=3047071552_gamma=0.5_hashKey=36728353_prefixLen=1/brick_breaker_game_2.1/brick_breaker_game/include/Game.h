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
 * The Game class manages the overall game lifecycle, coordinates
 * interactions between game entities, and controls the game loop.
 */
class Game {
private:
    Ball& ball;          ///< Reference to the game ball
    Paddle& paddle;      ///< Reference to the player paddle
    Brick& brick;        ///< Reference to a brick
    Collision& collision;///< Reference to collision detector
    Score& score;        ///< Reference to score manager

public:
    /**
     * @brief Construct a new Game object
     * 
     * @param ball Reference to the game ball
     * @param paddle Reference to the player paddle
     * @param brick Reference to a brick
     * @param collision Reference to collision detector
     * @param score Reference to score manager
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, 
         Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method orchestrates the game execution, handling
     * ball movement, paddle control, collision detection,
     * and score updates.
     * 
     * @return int Exit code
     */
    int run();
};

#endif // GAME_H