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
     * @brief Construct a new Game object
     */
    Game();

    /**
     * @brief Run the main game loop
     * 
     * Executes the game loop which handles bird movement, pipe updates,
     * collision detection, and score management until the game ends.
     */
    void run();

private:
    Bird& bird_;      ///< Reference to the bird entity
    Pipe& pipe_;      ///< Reference to the pipe entity
    Score& score_;    ///< Reference to the score manager
};

#endif // GAME_H