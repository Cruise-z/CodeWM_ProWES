#ifndef GAME_H
#define GAME_H

class Ball;
class Paddle;
class Brick;
class Collision;
class Score;

/**
 * @brief Main game orchestrator that manages the game lifecycle and interactions
 * 
 * The Game class controls the overall game flow, coordinates between different
 * game entities, and handles the main game loop. It owns instances of all
 * game components and delegates responsibilities to them.
 */
class Game {
private:
    Ball ball;          ///< The game ball entity
    Paddle paddle;      ///< The player paddle
    Brick brick;        ///< The breakable brick
    Collision collision;///< Collision detection logic
    Score score;        ///< Game scoring system

public:
    /**
     * @brief Run the main game loop
     * 
     * This method starts the game execution and manages the game cycle
     * including updating game state and handling events until the game ends.
     * 
     * @return int Exit status code
     */
    int run();
};

#endif // GAME_H