#ifndef GAME_H
#define GAME_H

class Bird;
class Pipe;
class Score;

/**
 * @brief Game class orchestrates the main game loop and manages game components.
 * 
 * This class serves as the central coordinator for the Flappy Bird game,
 * managing the lifecycle and interactions between the bird, pipes, and score.
 */
class Game {
public:
    /**
     * @brief Run the main game loop.
     * 
     * This method initializes the game state and executes the main game loop
     * until the game ends. It coordinates updates to the bird, pipes, and score.
     */
    void run();

private:
    Bird bird;     ///< Instance of the bird entity
    Pipe pipe;     ///< Instance of the pipe entity  
    Score score;   ///< Instance of the score manager
};

#endif // GAME_H