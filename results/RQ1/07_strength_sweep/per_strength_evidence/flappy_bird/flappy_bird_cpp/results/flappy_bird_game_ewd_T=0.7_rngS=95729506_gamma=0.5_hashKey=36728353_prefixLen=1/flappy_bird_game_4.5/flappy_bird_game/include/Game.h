#ifndef GAME_H
#define GAME_H

class Bird;
class Pipe;
class Score;

/**
 * @brief Orchestrates the Flappy Bird game logic
 * 
 * The Game class manages the lifecycle of the game, coordinating
 * between the Bird, Pipe, and Score components.
 */
class Game {
public:
    /**
     * @brief Runs the main game loop
     * 
     * This method controls the game execution flow, calling
     * the appropriate methods on Bird, Pipe, and Score objects
     * to update their states.
     */
    void run();

private:
    Bird bird;      ///< The bird entity in the game
    Pipe pipe;      ///< The pipe obstacle in the game
    Score score;    ///< The score tracking system
};

#endif // GAME_H