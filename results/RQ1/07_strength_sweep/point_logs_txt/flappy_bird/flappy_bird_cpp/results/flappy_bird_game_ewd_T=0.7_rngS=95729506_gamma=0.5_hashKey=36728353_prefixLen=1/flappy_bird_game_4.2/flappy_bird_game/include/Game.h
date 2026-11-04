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
     * This method contains the primary game execution flow,
     * handling updates to bird position, pipe movement,
     * and score tracking.
     */
    void run();

private:
    Bird bird;      ///< The game's bird entity
    Pipe pipe;      ///< The game's pipe entity
    Score score;    ///< The game's score tracking system
};

#endif // GAME_H