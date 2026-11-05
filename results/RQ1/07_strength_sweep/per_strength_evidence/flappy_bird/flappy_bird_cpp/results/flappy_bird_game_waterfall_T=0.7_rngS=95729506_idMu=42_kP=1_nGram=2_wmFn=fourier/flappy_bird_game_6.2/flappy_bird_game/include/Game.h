#ifndef GAME_H
#define GAME_H

class Bird;
class Pipe;
class Score;

/**
 * @brief Game class orchestrates the main game loop and manages game entities
 * 
 * This class serves as the central coordinator for the Flappy Bird game,
 * managing the lifecycle and interactions between the bird, pipes, and score.
 */
class Game {
public:
    /**
     * @brief Run the main game loop
     * 
     * Executes the game loop which handles updates to the bird's position,
     * pipe movement, and score calculation.
     */
    void run();

private:
    Bird bird;      ///< The bird entity in the game
    Pipe pipe;      ///< The pipe entity in the game
    Score score;    ///< The score tracking component
};

#endif // GAME_H