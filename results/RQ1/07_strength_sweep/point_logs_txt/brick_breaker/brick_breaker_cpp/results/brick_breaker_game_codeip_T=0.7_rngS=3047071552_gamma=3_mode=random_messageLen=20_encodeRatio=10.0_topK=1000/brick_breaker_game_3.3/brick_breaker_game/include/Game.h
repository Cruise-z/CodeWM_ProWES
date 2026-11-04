#ifndef GAME_H
#define GAME_H

#include <string>

// Forward declarations for domain entities
class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Game class orchestrates the main game loop and coordinates
 *        all game entities and their interactions.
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
     */
    Game();

    /**
     * @brief Destroy the Game object
     */
    ~Game();

    /**
     * @brief Run the main game loop
     * @return std::string Status message
     */
    std::string run();
};

#endif // GAME_H