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
 * The Game class manages the overall game flow, coordinates
 * between game entities, and controls the game loop.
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
     * @param score Reference to the score tracker
     */
    Game(Ball& ball, Paddle& paddle, Brick& brick, Collision& collision, Score& score);

    /**
     * @brief Run the main game loop
     * 
     * This method orchestrates the game flow by calling
     * the appropriate methods on game entities and handling
     * game logic such as collision detection and score updates.
     * 
     * @return int Exit status of the game
     */
    int run();
};

#endif // GAME_H