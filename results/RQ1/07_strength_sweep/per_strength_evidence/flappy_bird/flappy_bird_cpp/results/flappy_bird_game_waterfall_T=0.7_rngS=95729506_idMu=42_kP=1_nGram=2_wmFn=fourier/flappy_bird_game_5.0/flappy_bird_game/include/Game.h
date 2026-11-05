#ifndef GAME_H
#define GAME_H

class Bird;
class Pipe;
class Score;

/**
 * @brief Game class orchestrates the main game loop and manages game entities.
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
     * Executes the game loop which handles bird movement, pipe generation/movement,
     * collision detection, and score updates.
     */
    void run();

private:
    Bird& bird;      ///< Reference to the bird entity
    Pipe& pipe;      ///< Reference to the pipe entity  
    Score& score;    ///< Reference to the score tracking system
};

#endif // GAME_H