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
     * This method contains the primary game loop logic that orchestrates
     * the behavior of all game entities including bird movement, pipe generation,
     * and score updates.
     */
    void run();

private:
    Bird bird;     ///< The bird entity in the game
    Pipe pipe;     ///< The pipe entity in the game
    Score score;   ///< The score tracking component
};

#endif // GAME_H