#ifndef GAME_H
#define GAME_H

class Bird;
class Pipe;
class Score;

/**
 * @brief Main game orchestration class
 * 
 * This class coordinates the game loop and manages the interaction
 * between the bird, pipes, and score systems.
 */
class Game {
public:
    /**
     * @brief Run the main game loop
     * 
     * This method contains the primary game logic loop that
     * orchestrates the behavior of all game entities.
     */
    void run();

private:
    Bird bird;      ///< The bird entity in the game
    Pipe pipe;      ///< The pipe entity in the game
    Score score;    ///< The score tracking system
};

#endif // GAME_H